CREATE DATABASE DentalClinic;
GO
USE DentalClinic;
GO
CREATE TABLE Roles (id INT IDENTITY PRIMARY KEY, name NVARCHAR(30) NOT NULL UNIQUE, description NVARCHAR(200) NULL);
CREATE TABLE Doctors (id INT IDENTITY PRIMARY KEY, full_name NVARCHAR(200) NOT NULL, specialization NVARCHAR(50) NOT NULL, first_appointment_date DATE NULL, experience_years INT NULL);
CREATE TABLE Users (id INT IDENTITY PRIMARY KEY, username NVARCHAR(80) NOT NULL UNIQUE, password_hash NVARCHAR(255) NOT NULL, full_name NVARCHAR(200) NULL, role_id INT NOT NULL REFERENCES Roles(id), doctor_id INT NULL REFERENCES Doctors(id), created_at DATETIME2 NOT NULL DEFAULT GETDATE());
CREATE TABLE Patients (id INT IDENTITY PRIMARY KEY, full_name NVARCHAR(200) NOT NULL, birth_date DATE NULL, phone NVARCHAR(30) NULL, email NVARCHAR(100) NULL);
CREATE TABLE Services (id INT IDENTITY PRIMARY KEY, name NVARCHAR(200) NOT NULL, category NVARCHAR(50) NULL, price DECIMAL(10,2) NOT NULL, duration_min INT NOT NULL DEFAULT 30, description NVARCHAR(MAX) NULL);
CREATE TABLE Materials (id INT IDENTITY PRIMARY KEY, name NVARCHAR(200) NOT NULL, unit NVARCHAR(20) NOT NULL, price DECIMAL(10,2) NOT NULL);
CREATE TABLE Suppliers (id INT IDENTITY PRIMARY KEY, name NVARCHAR(200) NOT NULL, inn NVARCHAR(12) NULL, contact_person NVARCHAR(200) NULL);
CREATE TABLE Appointments (id INT IDENTITY PRIMARY KEY, patient_id INT NOT NULL REFERENCES Patients(id), doctor_id INT NOT NULL REFERENCES Doctors(id), visit_date DATETIME2 NOT NULL, complaints NVARCHAR(MAX) NULL, diagnosis NVARCHAR(MAX) NULL, treatment NVARCHAR(MAX) NULL, status NVARCHAR(30) NOT NULL DEFAULT N'planned');
CREATE TABLE AppointmentServices (appointment_id INT NOT NULL REFERENCES Appointments(id), service_id INT NOT NULL REFERENCES Services(id), quantity INT NOT NULL DEFAULT 1, PRIMARY KEY (appointment_id, service_id));
CREATE TABLE AppointmentMaterials (appointment_id INT NOT NULL REFERENCES Appointments(id), material_id INT NOT NULL REFERENCES Materials(id), quantity DECIMAL(10,2) NOT NULL, PRIMARY KEY (appointment_id, material_id));
CREATE TABLE SupplierMaterials (supplier_id INT NOT NULL REFERENCES Suppliers(id), material_id INT NOT NULL REFERENCES Materials(id), PRIMARY KEY (supplier_id, material_id));
CREATE TABLE AuditLog (id INT IDENTITY PRIMARY KEY, user_id INT NULL REFERENCES Users(id), action NVARCHAR(50) NOT NULL, object_repr NVARCHAR(255) NULL, created_at DATETIME2 NOT NULL DEFAULT GETDATE());
GO