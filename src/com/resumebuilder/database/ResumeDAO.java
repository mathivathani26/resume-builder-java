package com.resumebuilder.database;

import com.resumebuilder.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResumeDAO {

    private Connection getConn() {
        return DatabaseConnection.getInstance().getConnection();
    }

    // ─────────────────── PERSONAL DETAILS ───────────────────

    public boolean savePersonalDetails(PersonalDetails pd) {
        // Delete existing first
        deletePersonalDetails(pd.getUserId());
        String sql = "INSERT INTO personal_details (user_id, full_name, phone, email, address, linkedin, github, objective, profile_photo) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, pd.getUserId());
            ps.setString(2, pd.getFullName());
            ps.setString(3, pd.getPhone());
            ps.setString(4, pd.getEmail());
            ps.setString(5, pd.getAddress());
            ps.setString(6, pd.getLinkedin());
            ps.setString(7, pd.getGithub());
            ps.setString(8, pd.getObjective());
            if (pd.getProfilePhoto() != null)
                ps.setBytes(9, pd.getProfilePhoto());
            else
                ps.setNull(9, Types.BLOB);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Save personal details error: " + e.getMessage());
            return false;
        }
    }

    public PersonalDetails getPersonalDetails(int userId) {
        String sql = "SELECT * FROM personal_details WHERE user_id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                PersonalDetails pd = new PersonalDetails();
                pd.setId(rs.getInt("id"));
                pd.setUserId(rs.getInt("user_id"));
                pd.setFullName(rs.getString("full_name"));
                pd.setPhone(rs.getString("phone"));
                pd.setEmail(rs.getString("email"));
                pd.setAddress(rs.getString("address"));
                pd.setLinkedin(rs.getString("linkedin"));
                pd.setGithub(rs.getString("github"));
                pd.setObjective(rs.getString("objective"));
                pd.setProfilePhoto(rs.getBytes("profile_photo"));
                return pd;
            }
        } catch (SQLException e) {
            System.err.println("Get personal details error: " + e.getMessage());
        }
        return null;
    }

    private void deletePersonalDetails(int userId) {
        try (PreparedStatement ps = getConn().prepareStatement("DELETE FROM personal_details WHERE user_id = ?")) {
            ps.setInt(1, userId);
            ps.executeUpdate();
        } catch (SQLException e) { /* ignore */ }
    }

    // ─────────────────── EDUCATION ───────────────────

    public boolean saveEducation(Education edu) {
        deleteEducation(edu.getUserId());
        String sql = "INSERT INTO education (user_id, degree, college, university, cgpa, year_of_passing) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, edu.getUserId());
            ps.setString(2, edu.getDegree());
            ps.setString(3, edu.getCollege());
            ps.setString(4, edu.getUniversity());
            ps.setString(5, edu.getCgpa());
            ps.setString(6, edu.getYearOfPassing());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Save education error: " + e.getMessage());
            return false;
        }
    }

    public Education getEducation(int userId) {
        String sql = "SELECT * FROM education WHERE user_id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Education edu = new Education();
                edu.setId(rs.getInt("id"));
                edu.setUserId(rs.getInt("user_id"));
                edu.setDegree(rs.getString("degree"));
                edu.setCollege(rs.getString("college"));
                edu.setUniversity(rs.getString("university"));
                edu.setCgpa(rs.getString("cgpa"));
                edu.setYearOfPassing(rs.getString("year_of_passing"));
                return edu;
            }
        } catch (SQLException e) {
            System.err.println("Get education error: " + e.getMessage());
        }
        return null;
    }

    private void deleteEducation(int userId) {
        try (PreparedStatement ps = getConn().prepareStatement("DELETE FROM education WHERE user_id = ?")) {
            ps.setInt(1, userId);
            ps.executeUpdate();
        } catch (SQLException e) { /* ignore */ }
    }

    // ─────────────────── SKILLS ───────────────────

    public boolean saveSkills(Skills skills) {
        deleteSkills(skills.getUserId());
        String sql = "INSERT INTO skills (user_id, technical_skills, programming_languages, tools_technologies) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, skills.getUserId());
            ps.setString(2, skills.getTechnicalSkills());
            ps.setString(3, skills.getProgrammingLanguages());
            ps.setString(4, skills.getToolsTechnologies());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Save skills error: " + e.getMessage());
            return false;
        }
    }

    public Skills getSkills(int userId) {
        String sql = "SELECT * FROM skills WHERE user_id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Skills s = new Skills();
                s.setId(rs.getInt("id"));
                s.setUserId(rs.getInt("user_id"));
                s.setTechnicalSkills(rs.getString("technical_skills"));
                s.setProgrammingLanguages(rs.getString("programming_languages"));
                s.setToolsTechnologies(rs.getString("tools_technologies"));
                return s;
            }
        } catch (SQLException e) {
            System.err.println("Get skills error: " + e.getMessage());
        }
        return null;
    }

    private void deleteSkills(int userId) {
        try (PreparedStatement ps = getConn().prepareStatement("DELETE FROM skills WHERE user_id = ?")) {
            ps.setInt(1, userId);
            ps.executeUpdate();
        } catch (SQLException e) { /* ignore */ }
    }

    // ─────────────────── PROJECTS ───────────────────

    public boolean saveProject(Project project) {
        String sql = "INSERT INTO projects (user_id, project_title, description, technologies, duration) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, project.getUserId());
            ps.setString(2, project.getProjectTitle());
            ps.setString(3, project.getDescription());
            ps.setString(4, project.getTechnologies());
            ps.setString(5, project.getDuration());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Save project error: " + e.getMessage());
            return false;
        }
    }

    public List<Project> getProjects(int userId) {
        List<Project> list = new ArrayList<>();
        String sql = "SELECT * FROM projects WHERE user_id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Project p = new Project();
                p.setId(rs.getInt("id"));
                p.setUserId(rs.getInt("user_id"));
                p.setProjectTitle(rs.getString("project_title"));
                p.setDescription(rs.getString("description"));
                p.setTechnologies(rs.getString("technologies"));
                p.setDuration(rs.getString("duration"));
                list.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Get projects error: " + e.getMessage());
        }
        return list;
    }

    public boolean deleteProject(int projectId) {
        String sql = "DELETE FROM projects WHERE id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, projectId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Delete project error: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────── EXPERIENCE ───────────────────

    public boolean saveExperience(Experience exp) {
        String sql = "INSERT INTO experience (user_id, internship_name, company_name, duration, responsibilities) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, exp.getUserId());
            ps.setString(2, exp.getInternshipName());
            ps.setString(3, exp.getCompanyName());
            ps.setString(4, exp.getDuration());
            ps.setString(5, exp.getResponsibilities());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Save experience error: " + e.getMessage());
            return false;
        }
    }

    public List<Experience> getExperiences(int userId) {
        List<Experience> list = new ArrayList<>();
        String sql = "SELECT * FROM experience WHERE user_id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Experience exp = new Experience();
                exp.setId(rs.getInt("id"));
                exp.setUserId(rs.getInt("user_id"));
                exp.setInternshipName(rs.getString("internship_name"));
                exp.setCompanyName(rs.getString("company_name"));
                exp.setDuration(rs.getString("duration"));
                exp.setResponsibilities(rs.getString("responsibilities"));
                list.add(exp);
            }
        } catch (SQLException e) {
            System.err.println("Get experiences error: " + e.getMessage());
        }
        return list;
    }

    public boolean deleteExperience(int expId) {
        String sql = "DELETE FROM experience WHERE id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, expId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Delete experience error: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────── CERTIFICATIONS ───────────────────

    public boolean saveCertification(Certification cert) {
        String sql = "INSERT INTO certifications (user_id, certification_name, organization, year) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, cert.getUserId());
            ps.setString(2, cert.getCertificationName());
            ps.setString(3, cert.getOrganization());
            ps.setString(4, cert.getYear());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Save certification error: " + e.getMessage());
            return false;
        }
    }

    public List<Certification> getCertifications(int userId) {
        List<Certification> list = new ArrayList<>();
        String sql = "SELECT * FROM certifications WHERE user_id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Certification c = new Certification();
                c.setId(rs.getInt("id"));
                c.setUserId(rs.getInt("user_id"));
                c.setCertificationName(rs.getString("certification_name"));
                c.setOrganization(rs.getString("organization"));
                c.setYear(rs.getString("year"));
                list.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Get certifications error: " + e.getMessage());
        }
        return list;
    }

    public boolean deleteCertification(int certId) {
        String sql = "DELETE FROM certifications WHERE id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, certId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Delete certification error: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────── ACHIEVEMENTS ───────────────────

    public boolean saveAchievements(Achievement ach) {
        deleteAchievements(ach.getUserId());
        String sql = "INSERT INTO achievements (user_id, awards, competitions, extra_curricular) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, ach.getUserId());
            ps.setString(2, ach.getAwards());
            ps.setString(3, ach.getCompetitions());
            ps.setString(4, ach.getExtraCurricular());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Save achievements error: " + e.getMessage());
            return false;
        }
    }

    public Achievement getAchievements(int userId) {
        String sql = "SELECT * FROM achievements WHERE user_id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Achievement a = new Achievement();
                a.setId(rs.getInt("id"));
                a.setUserId(rs.getInt("user_id"));
                a.setAwards(rs.getString("awards"));
                a.setCompetitions(rs.getString("competitions"));
                a.setExtraCurricular(rs.getString("extra_curricular"));
                return a;
            }
        } catch (SQLException e) {
            System.err.println("Get achievements error: " + e.getMessage());
        }
        return null;
    }

    private void deleteAchievements(int userId) {
        try (PreparedStatement ps = getConn().prepareStatement("DELETE FROM achievements WHERE user_id = ?")) {
            ps.setInt(1, userId);
            ps.executeUpdate();
        } catch (SQLException e) { /* ignore */ }
    }

    // ─────────────────── RESUMES ───────────────────

    public boolean saveResumeMeta(int userId, String templateName, String pdfPath) {
        String sql = "INSERT INTO resumes (user_id, template_name, pdf_path) VALUES (?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, templateName);
            ps.setString(3, pdfPath);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Save resume meta error: " + e.getMessage());
            return false;
        }
    }

    public List<String[]> getSavedResumes(int userId) {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT id, template_name, pdf_path, created_date FROM resumes WHERE user_id = ? ORDER BY created_date DESC";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("id"),
                    rs.getString("template_name"),
                    rs.getString("pdf_path"),
                    rs.getString("created_date")
                });
            }
        } catch (SQLException e) {
            System.err.println("Get saved resumes error: " + e.getMessage());
        }
        return list;
    }

    public boolean deleteResumeMeta(int resumeId) {
        String sql = "DELETE FROM resumes WHERE id = ?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, resumeId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Delete resume error: " + e.getMessage());
            return false;
        }
    }
}
