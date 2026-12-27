namespace OOPConverted
{
    public class UserAccount
    {
        public string PatientName { get; set; } = string.Empty;
        public string Email { get; set; } = string.Empty;
        public string PatientMobile { get; set; } = string.Empty;
        public string Password { get; set; } = string.Empty;

        // Appointment data
        public string Doctor { get; set; } = string.Empty;
        public string Type { get; set; } = string.Empty;
        public string Date { get; set; } = string.Empty;
        public string Time { get; set; } = string.Empty;
        public string Status { get; set; } = string.Empty;
        public string Reason { get; set; } = string.Empty;
    }
}