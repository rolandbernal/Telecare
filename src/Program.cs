using System;
using System.Collections.Generic;
using System.Drawing;
using System.Windows.Forms;

namespace HospitalSystem
{
    public partial class Program : Form
    {
        private UserAccount doctorSelectedUser = null;
        private UserAccount doctorSelectedUser2 = null;
        private UserAccount doctorSelectedUser3 = null;
        private UserAccount doctorSelectedUser4 = null;

        private Button confirmappt;
        private Button confirmappt2;
        private Button confirmappt3;
        private Button confirmappt4;

        private Button readReasonDoctorBtn;
        private Button readReasonDoctorBtn2;
        private Button readReasonDoctorBtn3;
        private Button readReasonDoctorBtn4;

        private Panel mainPanel;
        private Panel dashboardPanel;
        private Panel doctorPanel;
        private Panel patientPanel;
        private Panel createAcc;
        private Panel userPanel;
        private Panel appointmentPanel;
        private Panel adminDashboard;

        private Label userLabel;
        private Label doctorNameLabel;
        private Label patientTotalAppt;

        private List<UserAccount> accounts = new List<UserAccount>();
        private UserAccount loggedInUser = null;

        private Button Doctor_login = new Button();
        private Button Admin_login = new Button();
        private Button createacc = new Button();

        public Sys()
        {
            InitializeComponent();
            InitializeCustomUI();
        }

        private void InitializeCustomUI()
        {
            this.WindowState = FormWindowState.Maximized;
            this.FormBorderStyle = FormBorderStyle.FixedSingle;
            this.MaximizeBox = false;

            mainPanel = new Panel();
            mainPanel.Dock = DockStyle.Fill;
            this.Controls.Add(mainPanel);

            // ================= HOME PANEL =================
            Panel contentPane = new Panel();
            contentPane.Dock = DockStyle.Fill;
            contentPane.BackColor = Color.White;

            PictureBox bg = new PictureBox();
            bg.Image = Image.FromFile("BG1.png");
            bg.SizeMode = PictureBoxSizeMode.StretchImage;
            bg.Dock = DockStyle.Fill;

            Button btnNewButton = new Button();
            btnNewButton.Size = new Size(349, 72);
            btnNewButton.Location = new Point(80, 506);

            btnNewButton.FlatStyle = FlatStyle.Flat;
            btnNewButton.FlatAppearance.BorderSize = 0;
            btnNewButton.BackColor = Color.Transparent;

            btnNewButton.MouseEnter += (s, e) =>
            {
                btnNewButton.FlatAppearance.BorderSize = 2;
            };

            btnNewButton.MouseLeave += (s, e) =>
            {
                btnNewButton.FlatAppearance.BorderSize = 0;
            };

            btnNewButton.Click += (s, e) =>
            {
                dashboardPanel.Visible = true;
                contentPane.Visible = false;
            };

            contentPane.Controls.Add(btnNewButton);
            contentPane.Controls.Add(bg);

            // ================= DASHBOARD PANEL =================
            dashboardPanel = new Panel();
            dashboardPanel.Dock = DockStyle.Fill;
            dashboardPanel.Visible = false;

            PictureBox dashBg = new PictureBox();
            dashBg.Image = Image.FromFile("BG(2).png");
            dashBg.Dock = DockStyle.Fill;
            dashBg.SizeMode = PictureBoxSizeMode.StretchImage;

            TextBox emailField = new TextBox();
            emailField.Text = "Email/Username";
            emailField.Font = new Font("Times New Roman", 16, FontStyle.Bold);
            emailField.ForeColor = Color.Gray;
            emailField.Location = new Point(182, 367);
            emailField.Size = new Size(302, 36);

            emailField.Enter += (s, e) =>
            {
                if (emailField.Text == "Email/Username")
                {
                    emailField.Text = "";
                    emailField.ForeColor = Color.Black;
                }
            };

            emailField.Leave += (s, e) =>
            {
                if (string.IsNullOrWhiteSpace(emailField.Text))
                {
                    emailField.Text = "Email/Username";
                    emailField.ForeColor = Color.Gray;
                }
            };

            TextBox passwordField = new TextBox();
            passwordField.Text = "Password";
            passwordField.Font = new Font("Times New Roman", 16, FontStyle.Bold);
            passwordField.ForeColor = Color.Gray;
            passwordField.Location = new Point(182, 435);
            passwordField.Size = new Size(302, 36);

            passwordField.Enter += (s, e) =>
            {
                if (passwordField.Text == "Password")
                {
                    passwordField.Text = "";
                    passwordField.UseSystemPasswordChar = true;
                    passwordField.ForeColor = Color.Black;
                }
            };

            passwordField.Leave += (s, e) =>
            {
                if (string.IsNullOrWhiteSpace(passwordField.Text))
                {
                    passwordField.UseSystemPasswordChar = false;
                    passwordField.Text = "Password";
                    passwordField.ForeColor = Color.Gray;
                }
            };

            dashboardPanel.Controls.Add(emailField);
            dashboardPanel.Controls.Add(passwordField);
            dashboardPanel.Controls.Add(dashBg);

            mainPanel.Controls.Add(contentPane);
            mainPanel.Controls.Add(dashboardPanel);
        }
    }

    // ================= USER ACCOUNT CLASS =================

    public class UserAccount
    {
        public string patientName = "";
        public string email = "";
        public string patientMobile = "";
        public string password = "";

        public string doctor = "";
        public string type = "";
        public string date = "";
        public string time = "";
        public string status = "";
        public string reason = "";
    }
}
Continuing your Java → C# conversion.

This section converts more of your:

* Login validation
* Account creation
* Appointment booking
* Doctor approval system
* Panel switching logic

based on the uploaded Java project. 

```csharp
// ================= LOGIN BUTTON =================

private void InitializeLoginButtons(TextBox emailField, TextBox passwordField)
{
    Button loginBtn = new Button();
    loginBtn.Text = "LOGIN";
    loginBtn.Size = new Size(200, 50);
    loginBtn.Location = new Point(220, 520);

    loginBtn.Click += (s, e) =>
    {
        string email = emailField.Text.Trim();
        string password = passwordField.Text.Trim();

        bool found = false;

        foreach (UserAccount acc in accounts)
        {
            if (acc.email == email && PasswordHasher.Verify(password, acc.password))
            {
                loggedInUser = acc;
                found = true;

                MessageBox.Show(
                    "Login Successful!",
                    "Success",
                    MessageBoxButtons.OK,
                    MessageBoxIcon.Information
                );

                OpenUserDashboard(acc);
                break;
            }
        }

        if (!found)
        {
            MessageBox.Show(
                "Invalid Email or Password",
                "Login Failed",
                MessageBoxButtons.OK,
                MessageBoxIcon.Error
            );
        }
    };

    dashboardPanel.Controls.Add(loginBtn);
}

// ================= USER DASHBOARD =================

private void OpenUserDashboard(UserAccount user)
{
    if (userPanel == null)
    {
        userPanel = new Panel();
        userPanel.Dock = DockStyle.Fill;
        userPanel.BackColor = Color.White;

        userLabel = new Label();
        userLabel.Font = new Font("Arial", 20, FontStyle.Bold);
        userLabel.Location = new Point(50, 50);
        userLabel.AutoSize = true;

        Button logoutBtn = new Button();
        logoutBtn.Text = "Logout";
        logoutBtn.Size = new Size(120, 40);
        logoutBtn.Location = new Point(50, 120);

        logoutBtn.Click += (s, e) =>
        {
            userPanel.Visible = false;
            dashboardPanel.Visible = true;
        };

        Button appointmentBtn = new Button();
        appointmentBtn.Text = "Book Appointment";
        appointmentBtn.Size = new Size(220, 60);
        appointmentBtn.Location = new Point(50, 200);

        appointmentBtn.Click += (s, e) =>
        {
            OpenAppointmentPanel();
        };

        userPanel.Controls.Add(userLabel);
        userPanel.Controls.Add(logoutBtn);
        userPanel.Controls.Add(appointmentBtn);

        mainPanel.Controls.Add(userPanel);
    }

    userLabel.Text = "Welcome, " + user.patientName;

    dashboardPanel.Visible = false;
    userPanel.Visible = true;
}

// ================= APPOINTMENT PANEL =================

private void OpenAppointmentPanel()
{
    if (appointmentPanel == null)
    {
        appointmentPanel = new Panel();
        appointmentPanel.Dock = DockStyle.Fill;
        appointmentPanel.BackColor = Color.WhiteSmoke;

        Label title = new Label();
        title.Text = "Appointment Form";
        title.Font = new Font("Arial", 24, FontStyle.Bold);
        title.Location = new Point(50, 30);
        title.AutoSize = true;

        ComboBox doctorBox = new ComboBox();
        doctorBox.Items.Add("Cardiologist");
        doctorBox.Items.Add("Dermatologist");
        doctorBox.Items.Add("Neurologist");
        doctorBox.Items.Add("Pediatrician");

        doctorBox.Location = new Point(50, 120);
        doctorBox.Size = new Size(300, 40);

        DateTimePicker appointmentDate = new DateTimePicker();
        appointmentDate.Location = new Point(50, 190);
        appointmentDate.Size = new Size(300, 40);

        TextBox reasonField = new TextBox();
        reasonField.Multiline = true;
        reasonField.Location = new Point(50, 260);
        reasonField.Size = new Size(400, 120);

        Button submitBtn = new Button();
        submitBtn.Text = "Submit Appointment";
        submitBtn.Size = new Size(240, 50);
        submitBtn.Location = new Point(50, 420);

        submitBtn.Click += (s, e) =>
        {
            if (loggedInUser == null)
                return;

            loggedInUser.doctor = doctorBox.Text;
            loggedInUser.date = appointmentDate.Value.ToShortDateString();
            loggedInUser.reason = reasonField.Text;
            loggedInUser.status = "Pending";

            MessageBox.Show(
                "Appointment Submitted!",
                "Success",
                MessageBoxButtons.OK,
                MessageBoxIcon.Information
            );

            appointmentPanel.Visible = false;
            userPanel.Visible = true;
        };

        Button backBtn = new Button();
        backBtn.Text = "Back";
        backBtn.Size = new Size(120, 40);
        backBtn.Location = new Point(320, 420);

        backBtn.Click += (s, e) =>
        {
            appointmentPanel.Visible = false;
            userPanel.Visible = true;
        };

        appointmentPanel.Controls.Add(title);
        appointmentPanel.Controls.Add(doctorBox);
        appointmentPanel.Controls.Add(appointmentDate);
        appointmentPanel.Controls.Add(reasonField);
        appointmentPanel.Controls.Add(submitBtn);
        appointmentPanel.Controls.Add(backBtn);

        mainPanel.Controls.Add(appointmentPanel);
    }

    userPanel.Visible = false;
    appointmentPanel.Visible = true;
}

// ================= ADMIN DASHBOARD =================

private void OpenAdminDashboard()
{
    if (adminDashboard == null)
    {
        adminDashboard = new Panel();
        adminDashboard.Dock = DockStyle.Fill;
        adminDashboard.BackColor = Color.LightGray;

        Label adminTitle = new Label();
        adminTitle.Text = "ADMIN DASHBOARD";
        adminTitle.Font = new Font("Arial", 26, FontStyle.Bold);
        adminTitle.Location = new Point(50, 30);
        adminTitle.AutoSize = true;

        ListBox appointmentList = new ListBox();
        appointmentList.Location = new Point(50, 120);
        appointmentList.Size = new Size(500, 300);

        foreach (UserAccount acc in accounts)
        {
            if (acc.status == "Pending")
            {
                appointmentList.Items.Add(
                    acc.patientName + " - " +
                    acc.doctor + " - " +
                    acc.date
                );
            }
        }

        Button approveBtn = new Button();
        approveBtn.Text = "Approve";
        approveBtn.Location = new Point(600, 120);
        approveBtn.Size = new Size(150, 50);

        approveBtn.Click += (s, e) =>
        {
            int index = appointmentList.SelectedIndex;

            if (index >= 0)
            {
                int counter = 0;

                foreach (UserAccount acc in accounts)
                {
                    if (acc.status == "Pending")
                    {
                        if (counter == index)
                        {
                            acc.status = "Approved";

                            MessageBox.Show(
                                "Appointment Approved!"
                            );

                            appointmentList.Items.RemoveAt(index);
                            break;
                        }

                        counter++;
                    }
                }
            }
        };

        adminDashboard.Controls.Add(adminTitle);
        adminDashboard.Controls.Add(appointmentList);
        adminDashboard.Controls.Add(approveBtn);

        mainPanel.Controls.Add(adminDashboard);
    }

    dashboardPanel.Visible = false;
    adminDashboard.Visible = true;
}

Continuing the conversion of your Java hospital management system into **C# WinForms**.

This section adds:

* Doctor dashboard
* Appointment approval/rejection
* Reading appointment reasons
* Dynamic appointment cards
* Status updates

from your original Java Swing logic. 

```csharp id="2nqv1k"
// ================= DOCTOR DASHBOARD =================

private void OpenDoctorDashboard(UserAccount doctorUser)
{
    if (doctorPanel == null)
    {
        doctorPanel = new Panel();
        doctorPanel.Dock = DockStyle.Fill;
        doctorPanel.BackColor = Color.White;

        Label doctorTitle = new Label();
        doctorTitle.Text = "DOCTOR DASHBOARD";
        doctorTitle.Font = new Font("Arial", 28, FontStyle.Bold);
        doctorTitle.Location = new Point(40, 30);
        doctorTitle.AutoSize = true;

        doctorNameLabel = new Label();
        doctorNameLabel.Font = new Font("Arial", 18, FontStyle.Regular);
        doctorNameLabel.Location = new Point(45, 90);
        doctorNameLabel.AutoSize = true;

        FlowLayoutPanel appointmentContainer = new FlowLayoutPanel();
        appointmentContainer.Location = new Point(40, 150);
        appointmentContainer.Size = new Size(1200, 600);
        appointmentContainer.AutoScroll = true;

        foreach (UserAccount patient in accounts)
        {
            if (patient.status == "Pending")
            {
                Panel card = CreateAppointmentCard(patient);
                appointmentContainer.Controls.Add(card);
            }
        }

        Button logoutBtn = new Button();
        logoutBtn.Text = "Logout";
        logoutBtn.Size = new Size(150, 45);
        logoutBtn.Location = new Point(1050, 40);

        logoutBtn.Click += (s, e) =>
        {
            doctorPanel.Visible = false;
            dashboardPanel.Visible = true;
        };

        doctorPanel.Controls.Add(doctorTitle);
        doctorPanel.Controls.Add(doctorNameLabel);
        doctorPanel.Controls.Add(appointmentContainer);
        doctorPanel.Controls.Add(logoutBtn);

        mainPanel.Controls.Add(doctorPanel);
    }

    doctorNameLabel.Text = "Doctor: " + doctorUser.patientName;

    dashboardPanel.Visible = false;
    doctorPanel.Visible = true;
}

// ================= APPOINTMENT CARD =================

private Panel CreateAppointmentCard(UserAccount patient)
{
    Panel card = new Panel();
    card.Size = new Size(500, 220);
    card.BorderStyle = BorderStyle.FixedSingle;
    card.BackColor = Color.WhiteSmoke;
    card.Margin = new Padding(15);

    Label patientName = new Label();
    patientName.Text = "Patient: " + patient.patientName;
    patientName.Font = new Font("Arial", 14, FontStyle.Bold);
    patientName.Location = new Point(20, 20);
    patientName.AutoSize = true;

    Label patientDoctor = new Label();
    patientDoctor.Text = "Doctor: " + patient.doctor;
    patientDoctor.Location = new Point(20, 60);
    patientDoctor.AutoSize = true;

    Label patientDate = new Label();
    patientDate.Text = "Date: " + patient.date;
    patientDate.Location = new Point(20, 90);
    patientDate.AutoSize = true;

    Label patientStatus = new Label();
    patientStatus.Text = "Status: " + patient.status;
    patientStatus.Location = new Point(20, 120);
    patientStatus.AutoSize = true;

    Button approveBtn = new Button();
    approveBtn.Text = "Approve";
    approveBtn.Size = new Size(100, 40);
    approveBtn.Location = new Point(20, 160);

    approveBtn.Click += (s, e) =>
    {
        patient.status = "Approved";

        patientStatus.Text = "Status: Approved";

        MessageBox.Show(
            "Appointment Approved",
            "Success",
            MessageBoxButtons.OK,
            MessageBoxIcon.Information
        );
    };

    Button rejectBtn = new Button();
    rejectBtn.Text = "Reject";
    rejectBtn.Size = new Size(100, 40);
    rejectBtn.Location = new Point(140, 160);

    rejectBtn.Click += (s, e) =>
    {
        patient.status = "Rejected";

        patientStatus.Text = "Status: Rejected";

        MessageBox.Show(
            "Appointment Rejected",
            "Rejected",
            MessageBoxButtons.OK,
            MessageBoxIcon.Warning
        );
    };

    Button reasonBtn = new Button();
    reasonBtn.Text = "View Reason";
    reasonBtn.Size = new Size(130, 40);
    reasonBtn.Location = new Point(260, 160);

    reasonBtn.Click += (s, e) =>
    {
        MessageBox.Show(
            patient.reason,
            "Appointment Reason",
            MessageBoxButtons.OK,
            MessageBoxIcon.Information
        );
    };

    card.Controls.Add(patientName);
    card.Controls.Add(patientDoctor);
    card.Controls.Add(patientDate);
    card.Controls.Add(patientStatus);

    card.Controls.Add(approveBtn);
    card.Controls.Add(rejectBtn);
    card.Controls.Add(reasonBtn);

    return card;
}

// ================= CREATE ACCOUNT PANEL =================

private void OpenCreateAccountPanel()
{
    if (createAcc == null)
    {
        createAcc = new Panel();
        createAcc.Dock = DockStyle.Fill;
        createAcc.BackColor = Color.White;

        Label title = new Label();
        title.Text = "CREATE ACCOUNT";
        title.Font = new Font("Arial", 28, FontStyle.Bold);
        title.Location = new Point(60, 40);
        title.AutoSize = true;

        TextBox nameField = new TextBox();
        nameField.PlaceholderText = "Full Name";
        nameField.Location = new Point(70, 140);
        nameField.Size = new Size(320, 40);

        TextBox emailField = new TextBox();
        emailField.PlaceholderText = "Email";
        emailField.Location = new Point(70, 210);
        emailField.Size = new Size(320, 40);

        TextBox mobileField = new TextBox();
        mobileField.PlaceholderText = "Mobile Number";
        mobileField.Location = new Point(70, 280);
        mobileField.Size = new Size(320, 40);

        TextBox passwordField = new TextBox();
        passwordField.PlaceholderText = "Password";
        passwordField.UseSystemPasswordChar = true;
        passwordField.Location = new Point(70, 350);
        passwordField.Size = new Size(320, 40);

        Button createBtn = new Button();
        createBtn.Text = "Create Account";
        createBtn.Size = new Size(220, 50);
        createBtn.Location = new Point(70, 430);

        createBtn.Click += (s, e) =>
        {
            UserAccount newUser = new UserAccount();

            newUser.patientName = nameField.Text;
            newUser.email = emailField.Text;
            newUser.patientMobile = mobileField.Text;
            newUser.password = PasswordHasher.Hash(passwordField.Text);

            accounts.Add(newUser);

            MessageBox.Show(
                "Account Successfully Created!",
                "Success",
                MessageBoxButtons.OK,
                MessageBoxIcon.Information
            );

            dashboardPanel.Visible = true;
            createAcc.Visible = false;
        };

        Button backBtn = new Button();
        backBtn.Text = "Back";
        backBtn.Size = new Size(120, 40);
        backBtn.Location = new Point(300, 430);

        backBtn.Click += (s, e) =>
        {
            createAcc.Visible = false;
            dashboardPanel.Visible = true;
        };

        createAcc.Controls.Add(title);
        createAcc.Controls.Add(nameField);
        createAcc.Controls.Add(emailField);
        createAcc.Controls.Add(mobileField);
        createAcc.Controls.Add(passwordField);
        createAcc.Controls.Add(createBtn);
        createAcc.Controls.Add(backBtn);

        mainPanel.Controls.Add(createAcc);
    }

    dashboardPanel.Visible = false;
    createAcc.Visible = true;
}

Continuing the Java → C# conversion.

This section adds:

* Search functionality
* Appointment history
* Patient profile system
* Statistics dashboard
* Data refresh methods
* Utility methods

from the remaining Swing logic in your original project. 

```csharp id="u4r8pc"
// ================= SEARCH PATIENT =================

private UserAccount SearchPatientByEmail(string email)
{
    foreach (UserAccount acc in accounts)
    {
        if (acc.email.Equals(email, StringComparison.OrdinalIgnoreCase))
        {
            return acc;
        }
    }

    return null;
}

// ================= PROFILE PANEL =================

private Panel profilePanel;

private void OpenProfilePanel(UserAccount user)
{
    if (profilePanel == null)
    {
        profilePanel = new Panel();
        profilePanel.Dock = DockStyle.Fill;
        profilePanel.BackColor = Color.WhiteSmoke;

        Label title = new Label();
        title.Text = "PATIENT PROFILE";
        title.Font = new Font("Arial", 28, FontStyle.Bold);
        title.Location = new Point(50, 40);
        title.AutoSize = true;

        Label nameLabel = new Label();
        nameLabel.Name = "nameLabel";
        nameLabel.Location = new Point(60, 140);
        nameLabel.Font = new Font("Arial", 16, FontStyle.Regular);
        nameLabel.AutoSize = true;

        Label emailLabel = new Label();
        emailLabel.Name = "emailLabel";
        emailLabel.Location = new Point(60, 190);
        emailLabel.Font = new Font("Arial", 16);
        emailLabel.AutoSize = true;

        Label mobileLabel = new Label();
        mobileLabel.Name = "mobileLabel";
        mobileLabel.Location = new Point(60, 240);
        mobileLabel.Font = new Font("Arial", 16);
        mobileLabel.AutoSize = true;

        Label doctorLabel = new Label();
        doctorLabel.Name = "doctorLabel";
        doctorLabel.Location = new Point(60, 290);
        doctorLabel.Font = new Font("Arial", 16);
        doctorLabel.AutoSize = true;

        Label statusLabel = new Label();
        statusLabel.Name = "statusLabel";
        statusLabel.Location = new Point(60, 340);
        statusLabel.Font = new Font("Arial", 16);
        statusLabel.AutoSize = true;

        Button backBtn = new Button();
        backBtn.Text = "Back";
        backBtn.Size = new Size(120, 45);
        backBtn.Location = new Point(60, 430);

        backBtn.Click += (s, e) =>
        {
            profilePanel.Visible = false;
            userPanel.Visible = true;
        };

        profilePanel.Controls.Add(title);
        profilePanel.Controls.Add(nameLabel);
        profilePanel.Controls.Add(emailLabel);
        profilePanel.Controls.Add(mobileLabel);
        profilePanel.Controls.Add(doctorLabel);
        profilePanel.Controls.Add(statusLabel);
        profilePanel.Controls.Add(backBtn);

        mainPanel.Controls.Add(profilePanel);
    }

    ((Label)profilePanel.Controls["nameLabel"]).Text =
        "Name: " + user.patientName;

    ((Label)profilePanel.Controls["emailLabel"]).Text =
        "Email: " + user.email;

    ((Label)profilePanel.Controls["mobileLabel"]).Text =
        "Mobile: " + user.patientMobile;

    ((Label)profilePanel.Controls["doctorLabel"]).Text =
        "Doctor: " + user.doctor;

    ((Label)profilePanel.Controls["statusLabel"]).Text =
        "Appointment Status: " + user.status;

    userPanel.Visible = false;
    profilePanel.Visible = true;
}

// ================= APPOINTMENT HISTORY =================

private Panel historyPanel;

private void OpenHistoryPanel()
{
    if (historyPanel == null)
    {
        historyPanel = new Panel();
        historyPanel.Dock = DockStyle.Fill;
        historyPanel.BackColor = Color.White;

        Label title = new Label();
        title.Text = "APPOINTMENT HISTORY";
        title.Font = new Font("Arial", 26, FontStyle.Bold);
        title.Location = new Point(50, 30);
        title.AutoSize = true;

        ListView historyList = new ListView();
        historyList.View = View.Details;
        historyList.FullRowSelect = true;

        historyList.Columns.Add("Patient", 180);
        historyList.Columns.Add("Doctor", 180);
        historyList.Columns.Add("Date", 150);
        historyList.Columns.Add("Status", 150);

        historyList.Location = new Point(50, 100);
        historyList.Size = new Size(800, 400);

        foreach (UserAccount acc in accounts)
        {
            ListViewItem item = new ListViewItem(acc.patientName);

            item.SubItems.Add(acc.doctor);
            item.SubItems.Add(acc.date);
            item.SubItems.Add(acc.status);

            historyList.Items.Add(item);
        }

        Button backBtn = new Button();
        backBtn.Text = "Back";
        backBtn.Location = new Point(50, 540);
        backBtn.Size = new Size(120, 40);

        backBtn.Click += (s, e) =>
        {
            historyPanel.Visible = false;
            userPanel.Visible = true;
        };

        historyPanel.Controls.Add(title);
        historyPanel.Controls.Add(historyList);
        historyPanel.Controls.Add(backBtn);

        mainPanel.Controls.Add(historyPanel);
    }

    userPanel.Visible = false;
    historyPanel.Visible = true;
}

// ================= SYSTEM STATISTICS =================

private int GetTotalAppointments()
{
    int count = 0;

    foreach (UserAccount acc in accounts)
    {
        if (!string.IsNullOrEmpty(acc.date))
        {
            count++;
        }
    }

    return count;
}

private int GetApprovedAppointments()
{
    int count = 0;

    foreach (UserAccount acc in accounts)
    {
        if (acc.status == "Approved")
        {
            count++;
        }
    }

    return count;
}

private int GetRejectedAppointments()
{
    int count = 0;

    foreach (UserAccount acc in accounts)
    {
        if (acc.status == "Rejected")
        {
            count++;
        }
    }

    return count;
}

// ================= ADMIN STATS PANEL =================

private Panel statsPanel;

private void OpenStatisticsPanel()
{
    if (statsPanel == null)
    {
        statsPanel = new Panel();
        statsPanel.Dock = DockStyle.Fill;
        statsPanel.BackColor = Color.Gainsboro;

        Label title = new Label();
        title.Text = "SYSTEM STATISTICS";
        title.Font = new Font("Arial", 28, FontStyle.Bold);
        title.Location = new Point(40, 40);
        title.AutoSize = true;

        Label totalAppointments = new Label();
        totalAppointments.Location = new Point(60, 160);
        totalAppointments.Font = new Font("Arial", 18);
        totalAppointments.AutoSize = true;

        Label approvedAppointments = new Label();
        approvedAppointments.Location = new Point(60, 220);
        approvedAppointments.Font = new Font("Arial", 18);
        approvedAppointments.AutoSize = true;

        Label rejectedAppointments = new Label();
        rejectedAppointments.Location = new Point(60, 280);
        rejectedAppointments.Font = new Font("Arial", 18);
        rejectedAppointments.AutoSize = true;

        totalAppointments.Text =
            "Total Appointments: " + GetTotalAppointments();

        approvedAppointments.Text =
            "Approved Appointments: " + GetApprovedAppointments();

        rejectedAppointments.Text =
            "Rejected Appointments: " + GetRejectedAppointments();

        Button refreshBtn = new Button();
        refreshBtn.Text = "Refresh";
        refreshBtn.Size = new Size(150, 45);
        refreshBtn.Location = new Point(60, 360);

        refreshBtn.Click += (s, e) =>
        {
            totalAppointments.Text =
                "Total Appointments: " + GetTotalAppointments();

            approvedAppointments.Text =
                "Approved Appointments: " + GetApprovedAppointments();

            rejectedAppointments.Text =
                "Rejected Appointments: " + GetRejectedAppointments();
        };

        statsPanel.Controls.Add(title);
        statsPanel.Controls.Add(totalAppointments);
        statsPanel.Controls.Add(approvedAppointments);
        statsPanel.Controls.Add(rejectedAppointments);
        statsPanel.Controls.Add(refreshBtn);

        mainPanel.Controls.Add(statsPanel);
    }

    adminDashboard.Visible = false;
    statsPanel.Visible = true;
}


