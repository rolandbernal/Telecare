using System.Security.Cryptography;

namespace OOPConverted
{
    public static class PasswordHasher
    {
        private const string Prefix = "$pbkdf2-sha256$";
        private const int Iterations = 210000;
        private const int SaltBytes = 16;
        private const int HashBytes = 32;

        public static bool IsHash(string? value) =>
            value != null && value.StartsWith(Prefix, StringComparison.Ordinal);

        public static string Hash(string password)
        {
            ArgumentException.ThrowIfNullOrEmpty(password);
            byte[] salt = RandomNumberGenerator.GetBytes(SaltBytes);
            using var deriveBytes = new Rfc2898DeriveBytes(
                password, salt, Iterations, HashAlgorithmName.SHA256);
            byte[] hash = deriveBytes.GetBytes(HashBytes);
            return $"{Prefix}{Iterations}${Convert.ToBase64String(salt)}${Convert.ToBase64String(hash)}";
        }

        public static bool Verify(string password, string? encoded)
        {
            if (string.IsNullOrEmpty(password) || !IsHash(encoded)) return false;
            string[] parts = encoded!.Substring(Prefix.Length).Split('$');
            if (parts.Length != 3 ||
                !int.TryParse(parts[0], out int iterations) ||
                iterations < 1 ||
                iterations > 10_000_000)
            {
                return false;
            }

            try
            {
                byte[] salt = Convert.FromBase64String(parts[1]);
                byte[] expected = Convert.FromBase64String(parts[2]);
                using var deriveBytes = new Rfc2898DeriveBytes(
                    password, salt, iterations, HashAlgorithmName.SHA256);
                byte[] actual = deriveBytes.GetBytes(expected.Length);
                return CryptographicOperations.FixedTimeEquals(expected, actual);
            }
            catch (FormatException)
            {
                return false;
            }
        }
    }
}
