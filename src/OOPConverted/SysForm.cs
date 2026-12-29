using System;
using System.Collections.Generic;
using System.Drawing;
using System.Linq;
using System.Windows.Forms;

namespace OOPConverted
{
    public class SysForm : Form
    {
        private List<UserAccount> accounts = new List<UserAccount>();
        private UserAccount? loggedInUser = null;

        // Panels
        private Panel homePanel = new Panel();
        private Panel dashboardPanel = new Panel();
        private Panel createAccountPanel = new Panel();
        private Panel userPanel = new Panel();
        private Panel appointmentPanel = new Panel();
        private Panel doctorPanel = new Panel();
        private Panel doctorDashboard = new Panel();
        private Panel adminPanel = new Panel();

        // Common controls used across panels (for simplicity)
        private TextBox emailField = new TextBox();
        private TextBox passwordField = new TextBox();
        private Label userLabel = new Label();

        // Appointment controls
        private ComboBox doctorCombo = new ComboBox();
        private ComboBox typeCombo = new ComboBox();
        private DateTimePicker datePicker = new DateTimePicker();
        private ComboBox hourCombo = new ComboBox();
        private ComboBox minuteCombo = new ComboBox();
        private ComboBox ampmCombo = new ComboBox();
        private TextBox reasonBox = new TextBox();

        // User summary labels
        private Label apptDoctor = new Label();
        private Label apptType = new Label();
        private Label apptDate = new Label();
        private Label apptStatus = new Label();

        // Doctor next slots
        private Label doctorNextPatient = new Label();
        private Label doctorNextMobile = new Label();
        private Label doctorNextStatus = new Label();
        private Button confirmSlotBtn = new Button();
		//default
        // Doctor credentials (fixed)
        private readonly (string email, string pass, string name)[] doctors = new[] {
            ("Andrei_Tecson@gmail.com","123","Andrei Tecson"),
            ("Roland_Bernal@gmail.com","123","Roland Bernal"),
            ("Eliza_De_Guzman@gmail.com","123","Eliza De Guzman")
        };

        private Label doctorNameLabel = new Label();

        public SysForm()
        {
            InitializeForm();
            InitializeHome();
            InitializeDashboard();
            InitializeCreateAccount();
            InitializeUserPanel();
            InitializeAppointmentPanel();
            InitializeDoctorPanel();
            InitializeDoctorDashboard();
            InitializeAdminPanel();

            ShowPanel(homePanel);
        }

        private void InitializeForm()
        {
            Text = "TeleCare+ (Converted)";
            Width = 1100;
            Height = 800;
            StartPosition = FormStartPosition.CenterScreen;
            FormBorderStyle = FormBorderStyle.FixedSingle;
            MaximizeBox = false;
        }

        private void ShowPanel(Panel p)
        {
            Controls.Clear();
            Controls.Add(p);
        }

        private void InitializeHome()
        {
            homePanel.Dock = DockStyle.Fill;
            var btn = new Button { Text = "Open Dashboard", Location = new Point(40, 40), Size = new Size(200, 40) };
            btn.Click += (s, e) => ShowPanel(dashboardPanel);
            homePanel.Controls.Add(btn);
        }

        private void InitializeDashboard()
        {
            dashboardPanel.Dock = DockStyle.Fill;
            var email = new TextBox { Location = new Point(40, 60), Width = 200, Text = "Email/Username" };
            email.GotFocus += (s,e)=> { if (email.Text=="Email/Username") email.Text = ""; };
            email.LostFocus += (s,e)=> { if (string.IsNullOrWhiteSpace(email.Text)) email.Text = "Email/Username"; };
            emailField = email;
            dashboardPanel.Controls.Add(email);

            var pass = new TextBox { Location = new Point(40, 110), Width = 200, Text = "Password" };
            pass.GotFocus += (s,e)=> { if (pass.Text=="Password") { pass.Text=""; pass.UseSystemPasswordChar = true;} };
            pass.LostFocus += (s,e)=> { if (string.IsNullOrWhiteSpace(pass.Text)) { pass.UseSystemPasswordChar = false; pass.Text="Password";} };
            passwordField = pass;
            dashboardPanel.Controls.Add(pass);

            var loginBtn = new Button { Text = "Login (Patient)", Location = new Point(40, 160), Size = new Size(200, 30) };
            loginBtn.Click += PatientLogin;
            dashboardPanel.Controls.Add(loginBtn);

            var doctorBtn = new Button { Text = "Doctor Login", Location = new Point(260, 60), Size = new Size(150, 30) };
            doctorBtn.Click += (s,e)=> ShowPanel(doctorPanel);
            dashboardPanel.Controls.Add(doctorBtn);

            var adminBtn = new Button { Text = "Admin Login", Location = new Point(260, 100), Size = new Size(150, 30) };
            adminBtn.Click += (s,e)=> ShowPanel(adminPanel);
            dashboardPanel.Controls.Add(adminBtn);

            var createAccBtn = new Button { Text = "Create Account", Location = new Point(40, 200), Size = new Size(200, 30) };
            createAccBtn.Click += (s,e)=> ShowPanel(createAccountPanel);
            dashboardPanel.Controls.Add(createAccBtn);
        }

        private void InitializeCreateAccount()
        {
            createAccountPanel.Dock = DockStyle.Fill;
            var email = new TextBox { Location = new Point(40, 40), Width = 300 };
            var mobile = new TextBox { Location = new Point(40, 80), Width = 300 };
            var pass = new TextBox { Location = new Point(40, 120), Width = 300, UseSystemPasswordChar = true };
            var btn = new Button { Text = "Create", Location = new Point(40, 160) };
            btn.Click += (s,e)=> {
                if (string.IsNullOrWhiteSpace(email.Text) || string.IsNullOrWhiteSpace(mobile.Text) || string.IsNullOrWhiteSpace(pass.Text)) {
                    MessageBox.Show("Please fill in all required fields!");
                    return;
                }
                var acc = new UserAccount { Email = email.Text.Trim(), Password = PasswordHasher.Hash(pass.Text.Trim()), PatientMobile = mobile.Text.Trim() };
                accounts.Add(acc);
                MessageBox.Show("Account created successfully!");
                email.Text = mobile.Text = pass.Text = string.Empty;
                ShowPanel(dashboardPanel);
            };
            createAccountPanel.Controls.AddRange(new Control[]{ email, mobile, pass, btn });
        }

        private void InitializeUserPanel()
        {
            userPanel.Dock = DockStyle.Fill;
            userLabel = new Label { Location = new Point(40, 20), Font = new Font("Segoe UI", 18), AutoSize = true };
            userPanel.Controls.Add(userLabel);

            apptDoctor = new Label { Location = new Point(40, 80), AutoSize = true };
            apptType = new Label { Location = new Point(40, 110), AutoSize = true };
            apptDate = new Label { Location = new Point(40, 140), AutoSize = true };
            apptStatus = new Label { Location = new Point(40, 170), AutoSize = true };
            var bookBtn = new Button { Text = "Book Appointment", Location = new Point(300, 80) };
            bookBtn.Click += (s,e)=> ShowPanel(appointmentPanel);
            var cancelBtn = new Button { Text = "Cancel Appointment", Location = new Point(300, 120) };
            cancelBtn.Click += CancelAppointment;
            userPanel.Controls.AddRange(new Control[]{ apptDoctor, apptType, apptDate, apptStatus, bookBtn, cancelBtn });
        }

        private void InitializeAppointmentPanel()
        {
            appointmentPanel.Dock = DockStyle.Fill;
            doctorCombo = new ComboBox { Location = new Point(40, 40), Width = 200, DropDownStyle = ComboBoxStyle.DropDownList };
            doctorCombo.Items.AddRange(new object[]{ "Andrei Tecson", "Roland Bernal", "Eliza De Guzman" });
            typeCombo = new ComboBox { Location = new Point(40, 80), Width = 200, DropDownStyle = ComboBoxStyle.DropDownList };
            typeCombo.Items.AddRange(new object[]{ "Online Consultation", "Virtual Check-up", "Telemedicine Session", "Video Call Appointment" });
            datePicker = new DateTimePicker { Location = new Point(40, 120), Format = DateTimePickerFormat.Short };
            hourCombo = new ComboBox { Location = new Point(40, 160), Width = 60 };
            for (int i=1;i<=12;i++) hourCombo.Items.Add(i.ToString("D2"));
            minuteCombo = new ComboBox { Location = new Point(110, 160), Width = 60 };
            for (int i=0;i<60;i++) minuteCombo.Items.Add(i.ToString("D2"));
            ampmCombo = new ComboBox { Location = new Point(180, 160), Width = 60 };
            ampmCombo.Items.AddRange(new object[]{ "AM","PM" });
            reasonBox = new TextBox { Location = new Point(40, 200), Width = 400, Height = 100, Multiline = true };
            var confirm = new Button { Text = "Confirm", Location = new Point(40, 320) };
            confirm.Click += ConfirmBooking;
            var cancel = new Button { Text = "Back", Location = new Point(140, 320) };
            cancel.Click += (s,e)=> ShowPanel(userPanel);
            appointmentPanel.Controls.AddRange(new Control[]{ doctorCombo, typeCombo, datePicker, hourCombo, minuteCombo, ampmCombo, reasonBox, confirm, cancel });
        }

        private void InitializeDoctorPanel()
        {
            doctorPanel.Dock = DockStyle.Fill;
            var email = new TextBox { Location = new Point(40, 40), Width = 200, Text = "Email/Username" };
            var pass = new TextBox { Location = new Point(40, 80), Width = 200, Text = "Password" };
            var login = new Button { Text = "Login", Location = new Point(40, 120) };
            login.Click += DoctorLogin;
            doctorPanel.Controls.AddRange(new Control[]{ email, pass, login });
        }

        private void InitializeDoctorDashboard()
        {
            doctorDashboard.Dock = DockStyle.Fill;
            doctorNameLabel = new Label { Location = new Point(40, 20), Font = new Font("Segoe UI", 18), AutoSize = true };
            doctorNextPatient = new Label { Location = new Point(40, 80), AutoSize = true };
            doctorNextMobile = new Label { Location = new Point(40, 110), AutoSize = true };
            doctorNextStatus = new Label { Location = new Point(40, 140), AutoSize = true };
            confirmSlotBtn = new Button { Text = "Review Slot", Location = new Point(260, 80) };
            confirmSlotBtn.Click += ReviewSelectedSlot;
            doctorDashboard.Controls.AddRange(new Control[]{ doctorNameLabel, doctorNextPatient, doctorNextMobile, doctorNextStatus, confirmSlotBtn });
        }

        private void InitializeAdminPanel()
        {
            adminPanel.Dock = DockStyle.Fill;
            var loginLabel = new Label { Text = "Admin Login - use Admin/admin", Location = new Point(40, 40), AutoSize = true };
            var email = new TextBox { Location = new Point(40, 80), Width = 200 };
            var pass = new TextBox { Location = new Point(40, 120), Width = 200 };
            var login = new Button { Text = "Login", Location = new Point(40, 160) };
            login.Click += (s,e)=> {
                if (email.Text=="Admin" && pass.Text=="admin") {
                    MessageBox.Show("Admin Login Successful");
                    ShowAdminDashboard();
                } else MessageBox.Show("Invalid Admin Credentials");
            };
            adminPanel.Controls.AddRange(new Control[]{ loginLabel, email, pass, login });
        }

        private void ShowAdminDashboard()
        {
            Controls.Clear();
            var panel = new Panel { Dock = DockStyle.Fill };
            var totalPatients = new Label { Text = "Total Patients: " + accounts.Count, Location = new Point(40, 40), AutoSize = true };
            var totalAppts = new Label { Text = "Total Appointments: " + accounts.Count(a=> !string.IsNullOrEmpty(a.Status)), Location = new Point(40, 80), AutoSize = true };
            var back = new Button { Text = "Back", Location = new Point(40, 120) };
            back.Click += (s,e)=> ShowPanel(dashboardPanel);
            panel.Controls.AddRange(new Control[]{ totalPatients, totalAppts, back });
            Controls.Add(panel);
        }

     
        private void PatientLogin(object? sender, EventArgs e)
        {
            var enteredEmail = emailField.Text.Trim();
            var enteredPassword = passwordField.Text.Trim();
            if (string.IsNullOrWhiteSpace(enteredEmail) || string.IsNullOrWhiteSpace(enteredPassword) || enteredEmail=="Email/Username" || enteredPassword=="Password") {
                MessageBox.Show("Please fill in both fields!");
                return;
            }
            loggedInUser = accounts.FirstOrDefault(a =>
                a.Email == enteredEmail &&
                PasswordHasher.Verify(enteredPassword, a.Password));
            if (loggedInUser==null) {
                if (!accounts.Any(a=> a.Email==enteredEmail)) { MessageBox.Show("No account found. Please create an account first."); return; }
                MessageBox.Show("Invalid! Wrong email or password!");
                return;
            }
            userLabel.Text = loggedInUser.Email.Split('@')[0] + "!";
            apptDoctor.Text = "Doctor: " + loggedInUser.Doctor;
            apptType.Text = "Type: " + loggedInUser.Type;
            apptDate.Text = "Date: " + loggedInUser.Date;
            apptStatus.Text = "Status: " + loggedInUser.Status;
            ShowPanel(userPanel);
        }

        private void ConfirmBooking(object? sender, EventArgs e)
        {
            if (doctorCombo.SelectedIndex==-1 || typeCombo.SelectedIndex==-1 || reasonBox.Text.Trim().Length==0) { MessageBox.Show("Please complete all fields!"); return; }
            if (loggedInUser==null) { MessageBox.Show("No logged in user. Please login first."); ShowPanel(dashboardPanel); return; }
            var selectedDoctor = (string)doctorCombo.SelectedItem;
            var selectedType = (string)typeCombo.SelectedItem;
            var selectedHour = hourCombo.SelectedItem?.ToString() ?? "00";
            var selectedMin = minuteCombo.SelectedItem?.ToString() ?? "00";
            var selectedAMPM = ampmCombo.SelectedItem?.ToString() ?? "AM";
            var selectedDate = datePicker.Value.ToShortDateString();
            var fullDateTime = selectedDate + " — " + selectedHour + ":" + selectedMin + " " + selectedAMPM;
            loggedInUser.Doctor = selectedDoctor;
            loggedInUser.Type = selectedType;
            loggedInUser.Date = fullDateTime;
            loggedInUser.Status = "Pending";
            loggedInUser.Reason = reasonBox.Text;
            loggedInUser.PatientName = loggedInUser.Email.Split('@')[0];
            apptDoctor.Text = "Doctor: " + selectedDoctor;
            apptType.Text = "Type: " + selectedType;
            apptDate.Text = "Date: " + fullDateTime;
            apptStatus.Text = "Status: Pending";
            ShowPanel(userPanel);
            ResetAppointmentFields();
        }

        private void ResetAppointmentFields()
        {
            doctorCombo.SelectedIndex = -1;
            typeCombo.SelectedIndex = -1;
            datePicker.Value = DateTime.Now;
            hourCombo.SelectedIndex = 0;
            minuteCombo.SelectedIndex = 0;
            ampmCombo.SelectedIndex = 0;
            reasonBox.Text = string.Empty;
        }

        private void CancelAppointment(object? sender, EventArgs e)
        {
            if (loggedInUser==null) { MessageBox.Show("No user logged in"); return; }
            var result = MessageBox.Show("Are you sure you want to cancel your appointment?", "Confirm", MessageBoxButtons.YesNo);
            if (result!= DialogResult.Yes) return;
            loggedInUser.Doctor = loggedInUser.Type = loggedInUser.Date = loggedInUser.Time = loggedInUser.Status = loggedInUser.Reason = string.Empty;
            apptDoctor.Text = apptType.Text = apptDate.Text = apptStatus.Text = string.Empty;
            ResetAppointmentFields();
        }

        private void DoctorLogin(object? sender, EventArgs e)
        {
           
            var tbs = doctorPanel.Controls.OfType<TextBox>().ToArray();
            if (tbs.Length<2) return;
            var email = tbs[0].Text.Trim();
            var pass = tbs[1].Text.Trim();
            var found = doctors.FirstOrDefault(d => d.email==email && d.pass==pass);
            if (string.IsNullOrEmpty(found.email)) { MessageBox.Show("Invalid doctor credentials!"); return; }
            MessageBox.Show("Doctor Login Successful!");
            doctorNameLabel.Text = "Dr. " + found.name + "!";
      
            var next = accounts.FirstOrDefault(a => a.Doctor==found.name && a.Status=="Pending");
            if (next!=null) {
                doctorNextPatient.Text = "Patient: " + next.PatientName;
                doctorNextMobile.Text = "Mobile: " + next.PatientMobile;
                doctorNextStatus.Text = "Status: Pending";
                confirmSlotBtn.Tag = next; 
            } else {
                doctorNextPatient.Text = "No pending appointments";
                doctorNextMobile.Text = string.Empty;
                doctorNextStatus.Text = string.Empty;
                confirmSlotBtn.Tag = null;
            }
            ShowPanel(doctorDashboard);
        }

        private void ReviewSelectedSlot(object? sender, EventArgs e)
        {
            if (confirmSlotBtn.Tag==null) { MessageBox.Show("No appointment selected!"); return; }
            var acc = (UserAccount)confirmSlotBtn.Tag;
            var dlg = MessageBox.Show("Approve this appointment for " + acc.PatientName + "?", "Review", MessageBoxButtons.YesNoCancel);
            if (dlg== DialogResult.Yes) { acc.Status = "Approved"; doctorNextStatus.Text = "Approved"; }
            else if (dlg== DialogResult.No) { acc.Status = "Declined"; doctorNextStatus.Text = "Declined"; }
        }
    }
}