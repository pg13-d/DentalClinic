USE DentalClinic;
GO
INSERT INTO Patients (full_name, phone) SELECT DISTINCT patient_name, patient_phone FROM raw_appointments;
INSERT INTO Doctors (full_name, specialization) SELECT DISTINCT doctor_name, specialization FROM raw_appointments;
INSERT INTO Appointments (patient_id, doctor_id, visit_date, status)
SELECT p.id, d.id, ra.visit_date, ra.status FROM raw_appointments ra
JOIN Patients p ON p.full_name = ra.patient_name AND p.phone = ra.patient_phone
JOIN Doctors d ON d.full_name = ra.doctor_name AND d.specialization = ra.specialization;
GO