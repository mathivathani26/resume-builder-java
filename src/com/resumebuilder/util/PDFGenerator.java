package com.resumebuilder.util;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.resumebuilder.model.*;
import java.io.FileOutputStream;
import java.util.List;

/**
 * Generates PDF resumes using iText 5.
 * Supports 4 templates: Professional, Modern, Creative, Minimalist.
 * Includes profile photo support.
 */
public class PDFGenerator {

    private static Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22, BaseColor.WHITE);
    private static Font bodyFont  = FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.DARK_GRAY);
    private static Font boldFont  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, BaseColor.BLACK);
    private static Font smallFont = FontFactory.getFont(FontFactory.HELVETICA, 9, BaseColor.GRAY);

    public static boolean generatePDF(ResumeData data, String outputPath) {
        try {
            String template = data.getTemplateName();
            switch (template) {
                case "Template 2: Modern Student Resume":
                    return generateModern(data, outputPath);
                case "Template 3: Creative Design Resume":
                    return generateCreative(data, outputPath);
                case "Template 4: Minimalist Resume":
                    return generateMinimalist(data, outputPath);
                default:
                    return generateProfessional(data, outputPath);
            }
        } catch (Exception e) {
            System.err.println("PDF generation error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // ═══════════════════════════════════════════════
    //  TEMPLATE 1 - PROFESSIONAL CORPORATE
    // ═══════════════════════════════════════════════
    private static boolean generateProfessional(ResumeData data, String path) throws Exception {
        Document doc = new Document(PageSize.A4, 40, 40, 40, 40);
        PdfWriter.getInstance(doc, new FileOutputStream(path));
        doc.open();

        PersonalDetails pd = data.getPersonalDetails();
        BaseColor headerColor = new BaseColor(37, 99, 235);

        // ── Header Banner with Photo ──
        boolean hasPhoto = pd != null && pd.getProfilePhoto() != null && pd.getProfilePhoto().length > 0;
        PdfPTable header = new PdfPTable(hasPhoto ? 2 : 1);
        header.setWidthPercentage(100);
        if (hasPhoto) {
            header.setWidths(new float[]{4f, 1f});
        }

        // Name and contact cell
        PdfPCell hCell = new PdfPCell();
        hCell.setBackgroundColor(headerColor);
        hCell.setPadding(20);
        hCell.setBorder(Rectangle.NO_BORDER);
        hCell.setVerticalAlignment(Element.ALIGN_MIDDLE);

        Font bigTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22, BaseColor.WHITE);
        String name = pd != null ? safeStr(pd.getFullName()) : "Your Name";
        hCell.addElement(new Paragraph(name, bigTitle));

        Font contactFont = FontFactory.getFont(FontFactory.HELVETICA, 9, BaseColor.WHITE);
        hCell.addElement(new Paragraph(buildContactLine(pd), contactFont));
        header.addCell(hCell);

        // Photo cell
        if (hasPhoto) {
            try {
                Image photo = Image.getInstance(pd.getProfilePhoto());
                photo.scaleToFit(80, 80);
                PdfPCell photoCell = new PdfPCell();
                photoCell.setBackgroundColor(headerColor);
                photoCell.setBorder(Rectangle.NO_BORDER);
                photoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                photoCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                photoCell.setPadding(10);
                photoCell.addElement(photo);
                header.addCell(photoCell);
            } catch (Exception e) {
                PdfPCell empty = new PdfPCell();
                empty.setBackgroundColor(headerColor);
                empty.setBorder(Rectangle.NO_BORDER);
                header.addCell(empty);
            }
        }

        doc.add(header);
        doc.add(Chunk.NEWLINE);

        // ── Career Objective ──
        if (pd != null && pd.getObjective() != null && !pd.getObjective().isEmpty()) {
            addSection(doc, "CAREER OBJECTIVE", headerColor);
            doc.add(new Paragraph(pd.getObjective(), bodyFont));
            doc.add(Chunk.NEWLINE);
        }

        // ── Education ──
        Education edu = data.getEducation();
        if (edu != null) {
            addSection(doc, "EDUCATION", headerColor);
            PdfPTable t = new PdfPTable(new float[]{3, 2});
            t.setWidthPercentage(100);
            t.addCell(styledCell(safeStr(edu.getDegree()) + " - " + safeStr(edu.getCollege()), boldFont));
            t.addCell(styledCell("CGPA: " + safeStr(edu.getCgpa()) + " | " + safeStr(edu.getYearOfPassing()), smallFont));
            t.addCell(styledCell(safeStr(edu.getUniversity()), bodyFont));
            t.addCell(styledCell("", bodyFont));
            doc.add(t);
            doc.add(Chunk.NEWLINE);
        }

        // ── Skills ──
        Skills skills = data.getSkills();
        if (skills != null) {
            addSection(doc, "SKILLS", headerColor);
            addSkillRow(doc, "Technical Skills", skills.getTechnicalSkills());
            addSkillRow(doc, "Programming Languages", skills.getProgrammingLanguages());
            addSkillRow(doc, "Tools & Technologies", skills.getToolsTechnologies());
            doc.add(Chunk.NEWLINE);
        }

        // ── Projects ──
        List<Project> projects = data.getProjects();
        if (projects != null && !projects.isEmpty()) {
            addSection(doc, "PROJECTS", headerColor);
            for (Project p : projects) {
                doc.add(new Paragraph(safeStr(p.getProjectTitle()), boldFont));
                doc.add(new Paragraph(
                    "Technologies: " + safeStr(p.getTechnologies()) + " | Duration: " + safeStr(p.getDuration()),
                    smallFont));
                doc.add(new Paragraph(safeStr(p.getDescription()), bodyFont));
                doc.add(Chunk.NEWLINE);
            }
        }

        // ── Experience ──
        List<Experience> exps = data.getExperiences();
        if (exps != null && !exps.isEmpty()) {
            addSection(doc, "EXPERIENCE", headerColor);
            for (Experience e : exps) {
                doc.add(new Paragraph(safeStr(e.getInternshipName()) + " - " + safeStr(e.getCompanyName()), boldFont));
                doc.add(new Paragraph("Duration: " + safeStr(e.getDuration()), smallFont));
                doc.add(new Paragraph(safeStr(e.getResponsibilities()), bodyFont));
                doc.add(Chunk.NEWLINE);
            }
        }

        // ── Certifications ──
        List<Certification> certs = data.getCertifications();
        if (certs != null && !certs.isEmpty()) {
            addSection(doc, "CERTIFICATIONS", headerColor);
            for (Certification c : certs) {
                doc.add(new Paragraph(
                    "* " + safeStr(c.getCertificationName()) + " - " +
                    safeStr(c.getOrganization()) + " (" + safeStr(c.getYear()) + ")",
                    bodyFont));
            }
            doc.add(Chunk.NEWLINE);
        }

        // ── Achievements ──
        Achievement ach = data.getAchievement();
        if (ach != null) {
            addSection(doc, "ACHIEVEMENTS", headerColor);
            if (ach.getAwards() != null && !ach.getAwards().isEmpty())
                doc.add(new Paragraph("Awards: " + ach.getAwards(), bodyFont));
            if (ach.getCompetitions() != null && !ach.getCompetitions().isEmpty())
                doc.add(new Paragraph("Competitions: " + ach.getCompetitions(), bodyFont));
            if (ach.getExtraCurricular() != null && !ach.getExtraCurricular().isEmpty())
                doc.add(new Paragraph("Extra-Curricular: " + ach.getExtraCurricular(), bodyFont));
        }

        doc.close();
        return true;
    }

    // ═══════════════════════════════════════════════
    //  TEMPLATE 2 - MODERN STUDENT
    // ═══════════════════════════════════════════════
    private static boolean generateModern(ResumeData data, String path) throws Exception {
        Document doc = new Document(PageSize.A4, 36, 36, 36, 36);
        PdfWriter.getInstance(doc, new FileOutputStream(path));
        doc.open();

        PersonalDetails pd = data.getPersonalDetails();
        BaseColor accent = new BaseColor(16, 185, 129);

        // ── Name bar with optional photo ──
        boolean hasPhoto = pd != null && pd.getProfilePhoto() != null && pd.getProfilePhoto().length > 0;
        PdfPTable nameBar = new PdfPTable(hasPhoto ? 2 : 1);
        nameBar.setWidthPercentage(100);
        if (hasPhoto) {
            nameBar.setWidths(new float[]{4f, 1f});
        }

        Font modernTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22, BaseColor.WHITE);
        PdfPCell nc = new PdfPCell(new Phrase(pd != null ? safeStr(pd.getFullName()) : "Name", modernTitle));
        nc.setBackgroundColor(accent);
        nc.setPadding(18);
        nc.setBorder(Rectangle.NO_BORDER);
        nc.setVerticalAlignment(Element.ALIGN_MIDDLE);
        nameBar.addCell(nc);

        if (hasPhoto) {
            try {
                Image photo = Image.getInstance(pd.getProfilePhoto());
                photo.scaleToFit(70, 70);
                PdfPCell photoCell = new PdfPCell();
                photoCell.setBackgroundColor(accent);
                photoCell.setBorder(Rectangle.NO_BORDER);
                photoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                photoCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                photoCell.setPadding(8);
                photoCell.addElement(photo);
                nameBar.addCell(photoCell);
            } catch (Exception ex) {
                PdfPCell empty = new PdfPCell();
                empty.setBackgroundColor(accent);
                empty.setBorder(Rectangle.NO_BORDER);
                nameBar.addCell(empty);
            }
        }
        doc.add(nameBar);

        // ── Two-column layout ──
        PdfPTable layout = new PdfPTable(new float[]{1.2f, 2f});
        layout.setWidthPercentage(100);
        layout.setSpacingBefore(10);

        // Left column
        PdfPCell left = new PdfPCell();
        left.setBorder(Rectangle.NO_BORDER);
        left.setBackgroundColor(new BaseColor(240, 253, 244));
        left.setPadding(12);

        appendChunk(left, "CONTACT\n", boldFont);
        if (pd != null) {
            appendChunk(left, safeStr(pd.getPhone()) + "\n", bodyFont);
            appendChunk(left, safeStr(pd.getEmail()) + "\n", bodyFont);
            appendChunk(left, safeStr(pd.getLinkedin()) + "\n", bodyFont);
            appendChunk(left, safeStr(pd.getGithub()) + "\n", bodyFont);
        }

        appendChunk(left, "\nSKILLS\n", boldFont);
        Skills sk = data.getSkills();
        if (sk != null) {
            appendChunk(left, safeStr(sk.getProgrammingLanguages()) + "\n", bodyFont);
            appendChunk(left, safeStr(sk.getToolsTechnologies()) + "\n", bodyFont);
        }

        List<Certification> certsLeft = data.getCertifications();
        if (certsLeft != null && !certsLeft.isEmpty()) {
            appendChunk(left, "\nCERTIFICATIONS\n", boldFont);
            for (Certification c : certsLeft) {
                appendChunk(left, "* " + safeStr(c.getCertificationName()) + "\n", bodyFont);
            }
        }
        layout.addCell(left);

        // Right column
        PdfPCell right = new PdfPCell();
        right.setBorder(Rectangle.NO_BORDER);
        right.setPadding(12);

        if (pd != null && pd.getObjective() != null && !pd.getObjective().isEmpty()) {
            appendChunk(right, "OBJECTIVE\n", boldFont);
            appendChunk(right, pd.getObjective() + "\n\n", bodyFont);
        }

        Education edu = data.getEducation();
        if (edu != null) {
            appendChunk(right, "EDUCATION\n", boldFont);
            appendChunk(right, safeStr(edu.getDegree()) + " - " + safeStr(edu.getCollege()) + "\n", bodyFont);
            appendChunk(right, safeStr(edu.getUniversity()) + " | " + safeStr(edu.getCgpa()) + " | " + safeStr(edu.getYearOfPassing()) + "\n\n", smallFont);
        }

        List<Project> projects = data.getProjects();
        if (projects != null && !projects.isEmpty()) {
            appendChunk(right, "PROJECTS\n", boldFont);
            for (Project p : projects) {
                appendChunk(right, safeStr(p.getProjectTitle()) + "\n", boldFont);
                appendChunk(right, safeStr(p.getDescription()) + "\n", bodyFont);
                appendChunk(right, "Tech: " + safeStr(p.getTechnologies()) + " | " + safeStr(p.getDuration()) + "\n\n", smallFont);
            }
        }

        List<Experience> exps = data.getExperiences();
        if (exps != null && !exps.isEmpty()) {
            appendChunk(right, "EXPERIENCE\n", boldFont);
            for (Experience e : exps) {
                appendChunk(right, safeStr(e.getInternshipName()) + " @ " + safeStr(e.getCompanyName()) + " (" + safeStr(e.getDuration()) + ")\n", boldFont);
                appendChunk(right, safeStr(e.getResponsibilities()) + "\n\n", bodyFont);
            }
        }

        Achievement ach = data.getAchievement();
        if (ach != null) {
            appendChunk(right, "ACHIEVEMENTS\n", boldFont);
            if (ach.getAwards() != null && !ach.getAwards().isEmpty())
                appendChunk(right, ach.getAwards() + "\n", bodyFont);
            if (ach.getCompetitions() != null && !ach.getCompetitions().isEmpty())
                appendChunk(right, ach.getCompetitions() + "\n", bodyFont);
        }

        layout.addCell(right);
        doc.add(layout);
        doc.close();
        return true;
    }

    // ═══════════════════════════════════════════════
    //  TEMPLATE 3 - CREATIVE DESIGN
    // ═══════════════════════════════════════════════
    private static boolean generateCreative(ResumeData data, String path) throws Exception {
        Document doc = new Document(PageSize.A4, 36, 36, 36, 36);
        PdfWriter.getInstance(doc, new FileOutputStream(path));
        doc.open();

        PersonalDetails pd = data.getPersonalDetails();
        BaseColor purple      = new BaseColor(124, 58, 237);
        BaseColor lightPurple = new BaseColor(237, 233, 254);

        Font nameFont  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 26, purple);
        Font sectionFt = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, purple);
        Font graySmall = FontFactory.getFont(FontFactory.HELVETICA, 9, BaseColor.GRAY);

        // ── Name + Photo row ──
        boolean hasPhoto = pd != null && pd.getProfilePhoto() != null && pd.getProfilePhoto().length > 0;
        if (hasPhoto) {
            PdfPTable topRow = new PdfPTable(new float[]{3f, 1f});
            topRow.setWidthPercentage(100);

            PdfPCell nameCell = new PdfPCell();
            nameCell.setBorder(Rectangle.NO_BORDER);
            nameCell.setPaddingBottom(4);
            nameCell.addElement(new Paragraph(pd != null ? safeStr(pd.getFullName()) : "Name", nameFont));
            nameCell.addElement(new Paragraph(buildContactLine(pd), graySmall));
            topRow.addCell(nameCell);

            try {
                Image photo = Image.getInstance(pd.getProfilePhoto());
                photo.scaleToFit(80, 80);
                PdfPCell photoCell = new PdfPCell();
                photoCell.setBorder(Rectangle.NO_BORDER);
                photoCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
                photoCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                photoCell.addElement(photo);
                topRow.addCell(photoCell);
            } catch (Exception ex) {
                PdfPCell empty = new PdfPCell();
                empty.setBorder(Rectangle.NO_BORDER);
                topRow.addCell(empty);
            }
            doc.add(topRow);
        } else {
            doc.add(new Paragraph(pd != null ? safeStr(pd.getFullName()) : "Name", nameFont));
            doc.add(new Paragraph(buildContactLine(pd), graySmall));
        }

        // Purple divider
        PdfPTable divider = new PdfPTable(1);
        divider.setWidthPercentage(100);
        divider.setSpacingBefore(4);
        divider.setSpacingAfter(4);
        PdfPCell divCell = new PdfPCell();
        divCell.setBorder(Rectangle.NO_BORDER);
        divCell.setBackgroundColor(purple);
        divCell.setFixedHeight(2f);
        divider.addCell(divCell);
        doc.add(divider);
        doc.add(Chunk.NEWLINE);

        // Sections
        if (pd != null && pd.getObjective() != null && !pd.getObjective().isEmpty()) {
            addCreativeSection(doc, "ABOUT ME", pd.getObjective(), sectionFt, lightPurple);
        }

        Education edu = data.getEducation();
        if (edu != null) {
            String eduText = safeStr(edu.getDegree()) + " | " + safeStr(edu.getCollege()) + "\n"
                    + safeStr(edu.getUniversity()) + " | CGPA: " + safeStr(edu.getCgpa())
                    + " | Year: " + safeStr(edu.getYearOfPassing());
            addCreativeSection(doc, "EDUCATION", eduText, sectionFt, lightPurple);
        }

        Skills sk = data.getSkills();
        if (sk != null) {
            String skText = "Languages: " + safeStr(sk.getProgrammingLanguages()) + "\n"
                    + "Technical: " + safeStr(sk.getTechnicalSkills()) + "\n"
                    + "Tools: " + safeStr(sk.getToolsTechnologies());
            addCreativeSection(doc, "SKILLS", skText, sectionFt, lightPurple);
        }

        List<Project> projs = data.getProjects();
        if (projs != null && !projs.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Project p : projs) {
                sb.append("* ").append(safeStr(p.getProjectTitle())).append("\n  ")
                  .append(safeStr(p.getDescription())).append("\n  Tech: ")
                  .append(safeStr(p.getTechnologies())).append(" | ")
                  .append(safeStr(p.getDuration())).append("\n\n");
            }
            addCreativeSection(doc, "PROJECTS", sb.toString().trim(), sectionFt, lightPurple);
        }

        List<Experience> exps = data.getExperiences();
        if (exps != null && !exps.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Experience e : exps) {
                sb.append("* ").append(safeStr(e.getInternshipName()))
                  .append(" @ ").append(safeStr(e.getCompanyName()))
                  .append(" (").append(safeStr(e.getDuration())).append(")\n  ")
                  .append(safeStr(e.getResponsibilities())).append("\n\n");
            }
            addCreativeSection(doc, "EXPERIENCE", sb.toString().trim(), sectionFt, lightPurple);
        }

        List<Certification> certs = data.getCertifications();
        if (certs != null && !certs.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Certification c : certs) {
                sb.append("* ").append(safeStr(c.getCertificationName()))
                  .append(" - ").append(safeStr(c.getOrganization()))
                  .append(" (").append(safeStr(c.getYear())).append(")\n");
            }
            addCreativeSection(doc, "CERTIFICATIONS", sb.toString().trim(), sectionFt, lightPurple);
        }

        Achievement ach = data.getAchievement();
        if (ach != null) {
            String achText = safeStr(ach.getAwards()) + "\n"
                    + safeStr(ach.getCompetitions()) + "\n"
                    + safeStr(ach.getExtraCurricular());
            if (!achText.trim().isEmpty()) {
                addCreativeSection(doc, "ACHIEVEMENTS", achText.trim(), sectionFt, lightPurple);
            }
        }

        doc.close();
        return true;
    }

    // ═══════════════════════════════════════════════
    //  TEMPLATE 4 - MINIMALIST
    // ═══════════════════════════════════════════════
    private static boolean generateMinimalist(ResumeData data, String path) throws Exception {
        Document doc = new Document(PageSize.A4, 54, 54, 54, 54);
        PdfWriter.getInstance(doc, new FileOutputStream(path));
        doc.open();

        PersonalDetails pd = data.getPersonalDetails();
        Font nameF    = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.BLACK);
        Font secF     = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, BaseColor.BLACK);
        Font bodyF    = FontFactory.getFont(FontFactory.HELVETICA, 10, new BaseColor(60, 60, 60));
        Font contactF = FontFactory.getFont(FontFactory.HELVETICA, 9, BaseColor.GRAY);

        // ── Name + Photo ──
        boolean hasPhoto = pd != null && pd.getProfilePhoto() != null && pd.getProfilePhoto().length > 0;
        if (hasPhoto) {
            PdfPTable topRow = new PdfPTable(new float[]{3f, 1f});
            topRow.setWidthPercentage(100);

            PdfPCell nameCell = new PdfPCell();
            nameCell.setBorder(Rectangle.NO_BORDER);
            nameCell.addElement(new Paragraph(pd != null ? safeStr(pd.getFullName()) : "Name", nameF));
            nameCell.addElement(new Paragraph(buildContactLine(pd), contactF));
            topRow.addCell(nameCell);

            try {
                Image photo = Image.getInstance(pd.getProfilePhoto());
                photo.scaleToFit(75, 75);
                PdfPCell photoCell = new PdfPCell();
                photoCell.setBorder(Rectangle.NO_BORDER);
                photoCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
                photoCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
                photoCell.addElement(photo);
                topRow.addCell(photoCell);
            } catch (Exception ex) {
                PdfPCell empty = new PdfPCell();
                empty.setBorder(Rectangle.NO_BORDER);
                topRow.addCell(empty);
            }
            doc.add(topRow);
        } else {
            doc.add(new Paragraph(pd != null ? safeStr(pd.getFullName()) : "Name", nameF));
            doc.add(new Paragraph(buildContactLine(pd), contactF));
        }

        // Thin black divider
        PdfPTable minLine = new PdfPTable(1);
        minLine.setWidthPercentage(100);
        minLine.setSpacingBefore(4);
        minLine.setSpacingAfter(4);
        PdfPCell minCell = new PdfPCell();
        minCell.setBorder(Rectangle.NO_BORDER);
        minCell.setBackgroundColor(BaseColor.BLACK);
        minCell.setFixedHeight(1f);
        minLine.addCell(minCell);
        doc.add(minLine);
        doc.add(Chunk.NEWLINE);

        if (pd != null && pd.getObjective() != null && !pd.getObjective().isEmpty()) {
            addMinSection(doc, "OBJECTIVE", pd.getObjective(), secF, bodyF);
        }

        Education edu = data.getEducation();
        if (edu != null) {
            addMinSection(doc, "EDUCATION",
                safeStr(edu.getDegree()) + "  " + safeStr(edu.getCollege()) + "\n"
                + safeStr(edu.getUniversity()) + "   CGPA: " + safeStr(edu.getCgpa())
                + "   " + safeStr(edu.getYearOfPassing()),
                secF, bodyF);
        }

        Skills sk = data.getSkills();
        if (sk != null) {
            addMinSection(doc, "SKILLS",
                safeStr(sk.getProgrammingLanguages()) + "   " + safeStr(sk.getToolsTechnologies()),
                secF, bodyF);
        }

        List<Project> projs = data.getProjects();
        if (projs != null && !projs.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Project p : projs) {
                sb.append(safeStr(p.getProjectTitle())).append("  [")
                  .append(safeStr(p.getDuration())).append("]\n")
                  .append(safeStr(p.getDescription())).append("\n\n");
            }
            addMinSection(doc, "PROJECTS", sb.toString().trim(), secF, bodyF);
        }

        List<Experience> exps = data.getExperiences();
        if (exps != null && !exps.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Experience e : exps) {
                sb.append(safeStr(e.getInternshipName())).append("  ")
                  .append(safeStr(e.getCompanyName())).append("  ")
                  .append(safeStr(e.getDuration())).append("\n")
                  .append(safeStr(e.getResponsibilities())).append("\n\n");
            }
            addMinSection(doc, "EXPERIENCE", sb.toString().trim(), secF, bodyF);
        }

        List<Certification> certs = data.getCertifications();
        if (certs != null && !certs.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Certification c : certs) {
                sb.append(safeStr(c.getCertificationName())).append("  ")
                  .append(safeStr(c.getOrganization())).append("  ")
                  .append(safeStr(c.getYear())).append("\n");
            }
            addMinSection(doc, "CERTIFICATIONS", sb.toString().trim(), secF, bodyF);
        }

        Achievement ach = data.getAchievement();
        if (ach != null) {
            String achText = safeStr(ach.getAwards()) + "\n" + safeStr(ach.getCompetitions());
            if (!achText.trim().isEmpty()) {
                addMinSection(doc, "ACHIEVEMENTS", achText.trim(), secF, bodyF);
            }
        }

        doc.close();
        return true;
    }

    // ═══════════════════════════════════════════════
    //  HELPER METHODS
    // ═══════════════════════════════════════════════

    private static void addSection(Document doc, String title, BaseColor color) throws DocumentException {
        Font f = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, color);
        Paragraph p = new Paragraph(title, f);
        p.setSpacingBefore(6);
        doc.add(p);
        PdfPTable line = new PdfPTable(1);
        line.setWidthPercentage(100);
        PdfPCell lineCell = new PdfPCell();
        lineCell.setBorder(Rectangle.NO_BORDER);
        lineCell.setBackgroundColor(color);
        lineCell.setFixedHeight(2f);
        line.addCell(lineCell);
        doc.add(line);
        doc.add(Chunk.NEWLINE);
    }

    private static void addSkillRow(Document doc, String label, String value) throws DocumentException {
        if (value == null || value.isEmpty()) return;
        Paragraph p = new Paragraph();
        p.add(new Chunk(label + ": ", boldFont));
        p.add(new Chunk(value, bodyFont));
        doc.add(p);
    }

    private static PdfPCell styledCell(String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(safeStr(text), font));
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setPadding(3);
        return cell;
    }

    private static void appendChunk(PdfPCell cell, String text, Font font) throws DocumentException {
        cell.addElement(new Paragraph(safeStr(text), font));
    }

    private static void addCreativeSection(Document doc, String title, String content,
                                           Font sectionFont, BaseColor bg) throws DocumentException {
        PdfPTable t = new PdfPTable(1);
        t.setWidthPercentage(100);
        t.setSpacingBefore(6);

        PdfPCell hdr = new PdfPCell(new Phrase(title, sectionFont));
        hdr.setBackgroundColor(bg);
        hdr.setBorder(Rectangle.NO_BORDER);
        hdr.setPaddingLeft(8);
        hdr.setPaddingTop(4);
        hdr.setPaddingBottom(4);
        t.addCell(hdr);

        PdfPCell body = new PdfPCell(new Phrase(safeStr(content), bodyFont));
        body.setBorder(Rectangle.NO_BORDER);
        body.setPadding(8);
        t.addCell(body);
        doc.add(t);
    }

    private static void addMinSection(Document doc, String title, String content,
                                      Font secF, Font bodyF) throws DocumentException {
        doc.add(new Paragraph(title, secF));
        doc.add(new Paragraph(safeStr(content), bodyF));
        doc.add(Chunk.NEWLINE);
    }

    private static String buildContactLine(PersonalDetails pd) {
        if (pd == null) return "";
        StringBuilder sb = new StringBuilder();
        if (pd.getPhone() != null && !pd.getPhone().isEmpty())
            sb.append(pd.getPhone()).append("  ");
        if (pd.getEmail() != null && !pd.getEmail().isEmpty())
            sb.append(pd.getEmail()).append("  ");
        if (pd.getLinkedin() != null && !pd.getLinkedin().isEmpty())
            sb.append(pd.getLinkedin()).append("  ");
        if (pd.getGithub() != null && !pd.getGithub().isEmpty())
            sb.append(pd.getGithub());
        return sb.toString().trim();
    }

    private static String safeStr(String s) {
        return s != null ? s : "";
    }
}