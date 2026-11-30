
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PatientDAO {

    // 1. INSERT - Register Patient
    public void addPatient(Patient p) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            ps.executeUpdate();

            System.out.println("Patient Registered Successfully");

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 2. SELECT - Display All Patients
    public void displayPatients() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Patient p = new Patient(
                    rs.getInt("patientId"),
                    rs.getString("patientName"),
                    rs.getInt("age"),
                    rs.getString("disease"),
                    rs.getString("doctorName"),
                    rs.getDouble("consultationFee")
                );

                p.displayDetails();

                System.out.println("----------------------");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 3. SELECT - Search Patient By ID
    public void searchPatient(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Patient p = new Patient(
                    rs.getInt("patientId"),
                    rs.getString("patientName"),
                    rs.getInt("age"),
                    rs.getString("disease"),
                    rs.getString("doctorName"),
                    rs.getDouble("consultationFee")
                );

                p.displayDetails();

            } else {

                System.out.println("Patient Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 4. UPDATE - Change Doctor Assignment
    public void updateDoctor(int id, String doctorName) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE patients SET doctorName = ? WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, doctorName);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Doctor Assignment Updated");

            } else {

                System.out.println("Patient Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }

    // 5. DELETE - Delete Patient
    public void deletePatient(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM patients WHERE patientId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Patient Deleted Successfully");

            } else {

                System.out.println("Patient Not Found");
            }

            con.close();

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}
