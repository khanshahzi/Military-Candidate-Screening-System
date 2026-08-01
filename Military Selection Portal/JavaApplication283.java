
package javaapplication283;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
interface Eligible {
    boolean isEligible();   
}
final class Applicant implements Serializable {
    private final String firstName, middleName, lastName;
    private final int age;
    private final String religion, gender, citizenship, schoolYear, fscYear;
    private final String placeOfBirth, homeAddress;
    private final LocalDate birthDate;
    private final boolean unmarried;
    private final boolean criminalRecord;
    private final int trainingYears;
    public Applicant(String firstName, String middleName, String lastName,
                     LocalDate birthDate, String religion, String gender,
                     String citizenship, String schoolYear, String fscYear,
                     String placeOfBirth, String homeAddress,
                     boolean unmarried, boolean criminalRecord, int trainingYears) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.religion = religion;
        this.gender = gender;
        this.citizenship = citizenship;
        this.schoolYear = schoolYear;
        this.fscYear = fscYear;
        this.placeOfBirth = placeOfBirth;
        this.homeAddress = homeAddress;
        this.unmarried = unmarried;
        this.criminalRecord = criminalRecord;
        this.trainingYears = trainingYears;
        this.age = Period.between(birthDate, LocalDate.now()).getYears();
    }
    public String getFullName() { 
        return firstName + " " + middleName + " " + lastName; }
    public int getAge() {
        return age; }
    public String getGender() { 
        return gender; }
    public boolean hasCriminalRecord() { 
        return criminalRecord; }
    public int getTrainingYears() { 
        return trainingYears; }
   @Override
    public String toString() {
        return getFullName() + " | Age: " + age + " | Gender: " + gender +  " | Training: " + trainingYears +
                " yrs | Criminal: " + criminalRecord;
    }
}

class PhysicalEvaluation implements Eligible {
    private final double height, weight;
    private final Applicant applicant; 

    public PhysicalEvaluation(Applicant applicant, double height, double weight) {
        this.applicant = applicant;
        this.height = height;
        this.weight = weight;
    }
@Override
    public boolean isEligible() {
        if (height < 160) return false;
        if (weight < 50 || weight > 90) return false;
        if (applicant.getGender().equals("Female") && applicant.getTrainingYears() > 3)
            return false;
        return true;
    }
    @Override
    public String toString() {
        return "Physical Passed: " + isEligible();
    }
}
class MedicalExamination implements Eligible {
 private final boolean visionClear, hearing, medicalHistoryClear;
  public MedicalExamination(boolean visionClear, boolean hearing, boolean medicalHistoryClear) {
        this.visionClear = visionClear;
        this.hearing = hearing;
        this.medicalHistoryClear = medicalHistoryClear;
    }

    @Override
    public boolean isEligible() {
        return visionClear && hearing && medicalHistoryClear;
    }

    @Override
    public String toString() {
        return "Medical Passed: " + isEligible();
    }
}
class IntelligenceTest implements Eligible {
    private final double iq, writing;
    public IntelligenceTest(double iq, double writing) {
        this.iq = iq;
        this.writing = writing;
    }
@Override
    public boolean isEligible() {
        if (iq < 0 || iq > 100 || writing < 0 || writing > 100)
            throw new IllegalArgumentException("Scores must be 0–100");
        return iq >= 80 && writing >= 80;
    }
    @Override
    public String toString() {
        return "Intelligence & Writing Passed: " + isEligible();
    }
}
class FileManager {
    public static void saveCandidates(ArrayList<Applicant> list, String fileName) {
        try {
            FileOutputStream fos = new FileOutputStream(fileName);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(list);
            oos.close();
            fos.close();
        } catch (IOException e) {
            System.out.println("Error while saving file");
        }
    }
    @SuppressWarnings("unchecked")
    public static ArrayList<Applicant> loadCandidates(String fileName) {
        ArrayList<Applicant> list = new ArrayList<>();

        try {
            FileInputStream fis = new FileInputStream(fileName);
            ObjectInputStream ois = new ObjectInputStream(fis);

            list = (ArrayList<Applicant>) ois.readObject();

            ois.close();
            fis.close();
        } catch (Exception e) {
            System.out.println("Error while loading file");
        }

        return list;
    }
}
class ScreeningFormGUI extends JFrame {
    private JTextField firstNameField, middleNameField, lastNameField;
    private JTextField birthDateField, religionField;
    private JRadioButton maleBtn, femaleBtn;
    private JComboBox<String> citizenshipBox;
    private JTextField schoolYearField, fscYearField;
    private JTextField placeOfBirthField, addressField;
    private JRadioButton unmarriedYes, unmarriedNo;
    private JTextField heightField, weightField;
    private JRadioButton visionClear, visionNotClear;
    private JRadioButton hearingYes, hearingNo;
    private JRadioButton medicalHistoryClear, medicalHistoryNotClear;
    private JRadioButton criminalYes, criminalNo;
    private JComboBox<Integer> trainingYearsBox;

    private JTextField intelligenceField, writingField;

    private JLabel physicalResultLabel, medicalResultLabel, testResultLabel;
    private JLabel eligibilityLabel;

    private JTextArea candidateListArea;
    private ArrayList<Applicant> candidates = new ArrayList<>();

    public ScreeningFormGUI() {
        setTitle("Military Enrollment System");
        setSize(1250,700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        buildGUI();
    }

    private void buildGUI() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        int y;

        JPanel leftPanel = new JPanel(new GridBagLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("Personal Info"));
        y=0;

        firstNameField = new JTextField(10);
        middleNameField = new JTextField(10);
        lastNameField = new JTextField(10);
        birthDateField = new JTextField("yyyy-MM-dd", 10);
        religionField = new JTextField(10);
        maleBtn = new JRadioButton("Male");
        femaleBtn = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleBtn); 
        genderGroup.add(femaleBtn);
        JPanel genderPanel = new JPanel();
        genderPanel.add(maleBtn); 
        genderPanel.add(femaleBtn);

        citizenshipBox = new JComboBox<>(new String[]{"Pak","Other"});
        schoolYearField = new JTextField(5);
        fscYearField = new JTextField(5);
        placeOfBirthField = new JTextField(10);
        addressField = new JTextField(10);
        unmarriedYes = new JRadioButton("Yes");
        unmarriedNo = new JRadioButton("No");
        ButtonGroup unmarriedGroup = new ButtonGroup();
        unmarriedGroup.add(unmarriedYes); 
        unmarriedGroup.add(unmarriedNo);
        JPanel unmarriedPanel = new JPanel(); unmarriedPanel.add(unmarriedYes); unmarriedPanel.add(unmarriedNo);

        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("First Name:"), gbc);
        gbc.gridx=1; leftPanel.add(firstNameField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Middle Name:"), gbc);
        gbc.gridx=1; leftPanel.add(middleNameField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx=1; leftPanel.add(lastNameField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Birthdate:"), gbc);
        gbc.gridx=1; leftPanel.add(birthDateField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Religion:"), gbc);
        gbc.gridx=1; leftPanel.add(religionField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Gender:"), gbc);
        gbc.gridx=1; leftPanel.add(genderPanel, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Citizenship:"), gbc);
        gbc.gridx=1; leftPanel.add(citizenshipBox, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Matric Year:"), gbc);
        gbc.gridx=1; leftPanel.add(schoolYearField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("FSC Year:"), gbc);
        gbc.gridx=1; leftPanel.add(fscYearField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Place of Birth:"), gbc);
        gbc.gridx=1; leftPanel.add(placeOfBirthField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx=1; leftPanel.add(addressField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; leftPanel.add(new JLabel("Unmarried:"), gbc);
        gbc.gridx=1; leftPanel.add(unmarriedPanel, gbc);

        // ---------- MIDDLE PANEL: Physical / Medical / Tests ----------
        JPanel middlePanel = new JPanel(new GridBagLayout());
        middlePanel.setBorder(BorderFactory.createTitledBorder("Physical / Medical & Tests"));
        gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        y=0;

        heightField = new JTextField(5);
        weightField = new JTextField(5);

        visionClear = new JRadioButton("Clear");
        visionNotClear = new JRadioButton("Not Clear");
        ButtonGroup visionGroup = new ButtonGroup();
        visionGroup.add(visionClear); visionGroup.add(visionNotClear);
        JPanel visionPanel = new JPanel(); visionPanel.add(visionClear); visionPanel.add(visionNotClear);

        hearingYes = new JRadioButton("Clear");
        hearingNo = new JRadioButton("Not Clear");
        ButtonGroup hearingGroup = new ButtonGroup(); hearingGroup.add(hearingYes); hearingGroup.add(hearingNo);
        JPanel hearingPanel = new JPanel(); hearingPanel.add(hearingYes); hearingPanel.add(hearingNo);
        medicalHistoryClear = new JRadioButton("Clear");
        medicalHistoryNotClear = new JRadioButton("Not Clear");
        ButtonGroup medicalGroup = new ButtonGroup(); medicalGroup.add(medicalHistoryClear); medicalGroup.add(medicalHistoryNotClear);
        JPanel medicalHistoryPanel = new JPanel(); medicalHistoryPanel.add(medicalHistoryClear); medicalHistoryPanel.add(medicalHistoryNotClear);

        criminalYes = new JRadioButton("Yes");
        criminalNo = new JRadioButton("No");
        ButtonGroup criminalGroup = new ButtonGroup(); criminalGroup.add(criminalYes); criminalGroup.add(criminalNo);
        JPanel criminalPanel = new JPanel(); criminalPanel.add(criminalYes); criminalPanel.add(criminalNo);

        trainingYearsBox = new JComboBox<>(new Integer[]{2,3,4});
        intelligenceField = new JTextField(5);
        writingField = new JTextField(5);

        physicalResultLabel = new JLabel("-");
        medicalResultLabel = new JLabel("-");
        testResultLabel = new JLabel("-");
        eligibilityLabel = new JLabel("Pending");

        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Height (cm):"), gbc);
        gbc.gridx=1; middlePanel.add(heightField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Weight (kg):"), gbc);
        gbc.gridx=1; middlePanel.add(weightField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Vision:"), gbc);
        gbc.gridx=1; middlePanel.add(visionPanel, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Hearing:"), gbc);
        gbc.gridx=1; middlePanel.add(hearingPanel, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Medical History:"), gbc);
        gbc.gridx=1; middlePanel.add(medicalHistoryPanel, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Criminal Record:"), gbc);
        gbc.gridx=1; middlePanel.add(criminalPanel, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Training Years:"), gbc);
        gbc.gridx=1; middlePanel.add(trainingYearsBox, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Intelligence Score:"), gbc);
        gbc.gridx=1; middlePanel.add(intelligenceField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Writing Score:"), gbc);
        gbc.gridx=1; middlePanel.add(writingField, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Physical Result:"), gbc);
        gbc.gridx=1; middlePanel.add(physicalResultLabel, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Medical Result:"), gbc);
        gbc.gridx=1; middlePanel.add(medicalResultLabel, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Test Result:"), gbc);
        gbc.gridx=1; middlePanel.add(testResultLabel, gbc); y++;
        gbc.gridx=0; gbc.gridy=y; middlePanel.add(new JLabel("Final Eligibility:"), gbc);
        gbc.gridx=1; middlePanel.add(eligibilityLabel, gbc);

        candidateListArea = new JTextArea(25,20);
        candidateListArea.setEditable(false);
        JScrollPane candidateScroll = new JScrollPane(candidateListArea);
        candidateScroll.setBorder(BorderFactory.createTitledBorder("All Candidates"));

        JButton submitBtn = new JButton("Submit");
        JButton clearBtn = new JButton("Clear");
        JButton showBtn = new JButton("Show Candidates");
        JButton exitBtn = new JButton("Exit");

        submitBtn.addActionListener(e -> submitApplicant());
        clearBtn.addActionListener(e -> clearFields());
        showBtn.addActionListener(e -> displayCandidates());
        exitBtn.addActionListener(e -> System.exit(0));

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(submitBtn); bottomPanel.add(clearBtn);
        bottomPanel.add(showBtn); bottomPanel.add(exitBtn);

        add(leftPanel, BorderLayout.WEST);
        add(middlePanel, BorderLayout.CENTER);
        add(candidateScroll, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    // ================= BACKEND LOGIC =================
    private void submitApplicant() {
    try {
        if (firstNameField.getText().isEmpty()) throw new Exception("First name required");
        if (lastNameField.getText().isEmpty()) throw new Exception("Last name required");
        if (!maleBtn.isSelected() && !femaleBtn.isSelected()) throw new Exception("Select gender");
        if (!unmarriedYes.isSelected()) throw new Exception("Applicant must be unmarried");

        int matricYear = Integer.parseInt(schoolYearField.getText());
        int fscYear = Integer.parseInt(fscYearField.getText());
        LocalDate dob = LocalDate.parse(birthDateField.getText(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        int birthYear = dob.getYear();
        int age = Period.between(dob, LocalDate.now()).getYears();

        if (age < 12 || age > 50)
            throw new Exception("Age must be between 12 and 50");

        double heightVal = Double.parseDouble(heightField.getText());
        if (heightVal < 140)
            throw new Exception("Height must be at least 140 cm");

        if (matricYear < birthYear + 10)
            throw new Exception("Matric year must be at least 10 years after birth year");
        if (fscYear < matricYear + 2)
            throw new Exception("FSC year must be at least 2 years after Matric year");

        boolean criminal = criminalYes.isSelected();

        Applicant a = new Applicant(
                firstNameField.getText(),
                middleNameField.getText(),
                lastNameField.getText(),
                dob,
                religionField.getText(),
                maleBtn.isSelected() ? "Male" : "Female",
                (String) citizenshipBox.getSelectedItem(),
                schoolYearField.getText(),
                fscYearField.getText(),
                placeOfBirthField.getText(),
                addressField.getText(),
                true,
                criminal,
                (Integer) trainingYearsBox.getSelectedItem()
        );

        // Check for duplicate
        boolean foundDuplicate = false;
        for (Applicant existing : candidates) {
            if (existing.getFullName().equals(a.getFullName())
                    && existing.getAge() == a.getAge()) {
                foundDuplicate = true;
                break;
            }
        }
        if (foundDuplicate) {
            JOptionPane.showMessageDialog(this, "Duplicate candidate! This person is already added.", "Duplicate Error",
            JOptionPane.ERROR_MESSAGE);
            return;
        }

        PhysicalEvaluation pe = new PhysicalEvaluation(a,
                Double.parseDouble(heightField.getText()),
                Double.parseDouble(weightField.getText()));

        boolean visionClearVal = visionClear.isSelected();

        MedicalExamination me = new MedicalExamination(
                visionClearVal,
                hearingYes.isSelected(),
                medicalHistoryClear.isSelected()
        );

        IntelligenceTest it = new IntelligenceTest(
                Double.parseDouble(intelligenceField.getText()),
                Double.parseDouble(writingField.getText())
        );

        boolean eligible = pe.isEligible() && me.isEligible() && it.isEligible() && !criminal;

        physicalResultLabel.setText(pe.toString());
        medicalResultLabel.setText(me.toString());
        testResultLabel.setText(it.toString());

        if (eligible) {
            eligibilityLabel.setText("YOU ARE ELIGIBLE ✔");
            eligibilityLabel.setForeground(Color.GREEN);
        } else {
            eligibilityLabel.setText("YOU ARE NOT ELIGIBLE ❌");
            eligibilityLabel.setForeground(Color.RED);

            String reasons = "Reasons for ineligibility:\n";
            if (!pe.isEligible())
                reasons += "- Physical evaluation failed (height/weight/training mismatch)\n";
            if (!visionClearVal)
                reasons += "- Vision not clear\n";
            if (!hearingYes.isSelected())
                reasons += "- Hearing not clear\n";
            if (!medicalHistoryClear.isSelected())
                reasons += "- Medical history not clear\n";
            if (!it.isEligible())
                reasons += "- IQ or Writing score below requirement\n";
            if (criminal)
                reasons += "- Criminal record present\n";

            JOptionPane.showMessageDialog(this, reasons, "Ineligibility Details", JOptionPane.WARNING_MESSAGE);
        }

        candidates.add(a);

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this,
                "Error: " + ex.getMessage(),
                "Input Error",
                JOptionPane.ERROR_MESSAGE);
    }
}

    private void clearFields() {
        firstNameField.setText(""); middleNameField.setText(""); lastNameField.setText("");
        birthDateField.setText("yyyy-MM-dd"); religionField.setText("");
        schoolYearField.setText(""); fscYearField.setText("");
        placeOfBirthField.setText(""); addressField.setText("");
        heightField.setText(""); weightField.setText("");
        intelligenceField.setText(""); writingField.setText("");
        physicalResultLabel.setText("-"); medicalResultLabel.setText("-"); testResultLabel.setText("-");
        eligibilityLabel.setText("Pending"); eligibilityLabel.setForeground(Color.BLACK);

        maleBtn.setSelected(false); femaleBtn.setSelected(false);
        unmarriedYes.setSelected(false); unmarriedNo.setSelected(false);
        visionClear.setSelected(false); visionNotClear.setSelected(false);
        hearingYes.setSelected(false); hearingNo.setSelected(false);
        medicalHistoryClear.setSelected(false); medicalHistoryNotClear.setSelected(false);
        criminalYes.setSelected(false); criminalNo.setSelected(false);
        trainingYearsBox.setSelectedIndex(0);
    }
private void displayCandidates() {
    String allText = "";
 for (Applicant a : candidates) {
        allText = allText + a + "\n";
    }
candidateListArea.setText(allText);
}
}

public class JavaApplication283 {

    public static void main(String[] args) {
       
 SwingUtilities.invokeLater(() -> new ScreeningFormGUI().setVisible(true));

 }
}