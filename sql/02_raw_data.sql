USE DentalClinic;
GO
CREATE TABLE raw_appointments (row_id INT IDENTITY PRIMARY KEY, appointment_ext_id INT NOT NULL, visit_date DATETIME2 NOT NULL, patient_name NVARCHAR(200) NOT NULL, patient_phone NVARCHAR(30) NULL, doctor_name NVARCHAR(200) NOT NULL, specialization NVARCHAR(50) NOT NULL, services NVARCHAR(MAX) NOT NULL, materials NVARCHAR(MAX) NULL, total_cost DECIMAL(10,2) NULL, status NVARCHAR(30) NOT NULL);
GO
INSERT INTO raw_appointments VALUES (101, '2024-01-15T09:00:00', N'Кузнецов Артем Викторович', N'+7-900-111-22-33', N'Иванов Иван Иванович', N'ортодонт', N'Пломбирование (1); Чистка (1)', N'Анестезия Ультракаин (2); Пломба (1)', 1371.00, N'Завершён');
GO