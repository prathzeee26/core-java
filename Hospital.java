class Hospital {
    public static String[] findDoctorsBySpecialization(String specialization) {
        if (specialization == "Cardiac Sciences") {
            String[] cs = {"Dr.Sonu","Dr.Roopa","Dr.Praveen","Dr.Gills","Dr.Aarav","Dr.Ishita","Dr.Dev","Dr.Kiara","Dr.Yuvan","Dr.Saanvi","Dr.Reyansh","Dr.Navya","Dr.Ayaan","Dr.Myra","Dr.Vivan"};
            return cs;
        } else if (specialization == "Dental Science") {
            String[] ds = {"Dr.Rakshan","Dr.Ria","Dr.MJ","Dr.Prath","Dr.Krivan","Dr.Tara","Dr.Abeer","Dr.Shraya","Dr.Zivaan","Dr.Anika","Dr.Devansh","Dr.Kavish","Dr.Aadhya","Dr.Ruhan","Dr.Mira"};
            return ds;
        } else if (specialization == "Dermatology") {
            String[] d = {"Dr.Pranav","Dr.Pavan","Dr.Rathan","Dr.Rakshan","Dr.Kabir","Dr.Anvika","Dr.Rishi","Dr.Diya","Dr.Abeer","Dr.Sharvi","Dr.Nivaan","Dr.Amara","Dr.Vedant","Dr.Rhea","Dr.Arnav"};
            return d;

        } else if (specialization == "Endocrinology") {
            String[] en = {"Dr.Raghav","Dr.Ayra","Dr.Ivaan","Dr.Suhani","Dr.Tanish","Dr.Krisha","Dr.Aadvik","Dr.Navisha","Dr.Rudvik","Dr.Aarna","Dr.Saisha","Dr.Vedika","Dr.Abeer","Dr.Tvesa","Dr.Yatin"};
            return en;

        } else if (specialization == "ENT") {
            String[] e = {"Dr.Ayaan","Dr.Shravya","Dr.Rishaan","Dr.Kiara","Dr.Aarohi","Dr.Devika","Dr.Keshav","Dr.Mehar","Dr.Ronav","Dr.Anaya","Dr.Tarush","Dr.Athira","Dr.Rachit","Dr.Saanjh","Dr.Kiaan"};
            return e;

        } else if (specialization == "Emergency and Trauma") {
            String[] d = {"Dr.Aadit","Dr.Ira","Dr.Krish","Dr.Saanika","Dr.Tanay","Dr.Nysa","Dr.Ritvik","Dr.Ahaana","Dr.Sahil","Dr.Ivanna","Dr.Kiaan","Dr.Mehar","Dr.Rayan","Dr.Shravya","Dr.Vihaan"};
            return d;

        } else if (specialization == "Foetal Medicine") {
            String[] d = {"Dr.Ruhaani","Dr.Abeer","Dr.Nirvaan","Dr.Krithik","Dr.Akira","Dr.Samarit","Dr.Abhira","Dr.Vihana","Dr.Ayden","Dr.Ishaani","Dr.Kriva","Dr.Riaan","Dr.Sharanya","Dr.Aarna","Dr.Devansh"};
            return d;

        } else if (specialization == "Gastroenterology and Hepatobiliary Sciences") {
            String[] d = {"Dr.Aadi","Dr.Swara","Dr.Tanmay","Dr.Mahira","Dr.Ruhan","Dr.Aarna","Dr.Iva","Dr.Samarit","Dr.Nirvaan","Dr.Vihana","Dr.Abeer","Dr.Krishiv","Dr.Ruhaani","Dr.Devansh","Dr.Sharanya"};
            return d;

        } else if (specialization == "General Surgery") {
            String[] d = {"Dr.Yashika","Dr.Zavian","Dr.Krivan","Dr.Aadira","Dr.Vedansh","Dr.Shruti","Dr.Ronav","Dr.Mira","Dr.Ayden","Dr.Saanvi","Dr.Navya","Dr.Tarun","Dr.Kabir","Dr.Anaya","Dr.Ritik"};
            return d;

        } else if (specialization == "Haematology") {
            String[] d = {"Dr.Iva","Dr.Abeer","Dr.Rudransh","Dr.Kashvi","Dr.Ahan","Dr.Sanya","Dr.Ishan","Dr.Aadya","Dr.Viraj","Dr.Tisha","Dr.Mridul","Dr.Suhani","Dr.Rishita","Dr.Aryan","Dr.Mysha"};
            return d;

        } else if (specialization == "Infectious Diseases") {
            String[] d = {"Dr.Zara","Dr.Aadvik","Dr.Ishanvi","Dr.Kriva","Dr.Rehan","Dr.Saanjh","Dr.Ayra","Dr.Riaan","Dr.Vanya","Dr.Aarohi","Dr.Shravan","Dr.Mayra","Dr.Nakul","Dr.Tvesa","Dr.Raghav"};
            return d;

        } else if (specialization == "Infertility medicine") {
            String[] d = {"Dr.Anaisha","Dr.Yug","Dr.Ritika","Dr.Athira","Dr.Vedika","Dr.Abeer","Dr.Tanish","Dr.Saisha","Dr.Kiaan","Dr.Rudransh","Dr.Aryan","Dr.Mysha","Dr.Sharvi","Dr.Krivan","Dr.Aarna"};
            return d;

        } else if (specialization == "Internal Medicine") {
            String[] d = {"Dr.Zaid","Dr.Mitali","Dr.Avir","Dr.Kavya","Dr.Sarthak","Dr.Amira","Dr.Vivan","Dr.Navisha","Dr.Abhira","Dr.Yatin","Dr.Iraaya","Dr.Ayush","Dr.Samaira","Dr.Krithik","Dr.Rachit"};
            return d;

        } else if (specialization == "Mental Health and Behavioural Sciences") {
            String[] d = {"Dr.Abeer","Dr.Ishita","Dr.Tara","Dr.Aarav","Dr.Navya","Dr.Rudra","Dr.Kiara","Dr.Mihika","Dr.Vivan","Dr.Tanvi","Dr.Dev","Dr.Saanvi","Dr.Ayaan","Dr.Reyansh","Dr.Myra"};
            return d;

        } else if (specialization == "Nephrology") {
            String[] d = {"Dr.Ritvik","Dr.Saanika","Dr.Aadit","Dr.Ira","Dr.Krish","Dr.Tanay","Dr.Nysa","Dr.Sahil","Dr.Ivanna","Dr.Kiaan","Dr.Mehar","Dr.Rayan","Dr.Shravya","Dr.Vihaan","Dr.Abeer"};
            return d;

        } else if (specialization == "Neurointerventional Radiology") {
            String[] d = {"Dr.Avyan","Dr.Siya","Dr.Darsh","Dr.Naira","Dr.Yashvi","Dr.Aarush","Dr.Pihu","Dr.Zivaan","Dr.Aanya","Dr.Ivaan","Dr.Tara","Dr.Ronav","Dr.Sarika","Dr.Devika","Dr.Samar"};
            return d;

        } else if (specialization == "Neurology") {
            String[] d = {"Dr.Abeer","Dr.Krivan","Dr.Sharvi","Dr.Rudvik","Dr.Aadvik","Dr.Navisha","Dr.Saisha","Dr.Vedika","Dr.Abeer","Dr.Tvesa","Dr.Yatin","Dr.Raghav","Dr.Ayra","Dr.Ivaan","Dr.Suhani"};
            return d;

        } else if (specialization == "Neurosurgery") {
            String[] d = {"Dr.Ahaan","Dr.Samaira","Dr.Kavish","Dr.Aadhya","Dr.Ruhan","Dr.Mira","Dr.Devansh","Dr.Kiara","Dr.Aarohi","Dr.Saanvi","Dr.Ritik","Dr.Navya","Dr.Ayaan","Dr.Tanvi","Dr.Ishita"};
            return d;

        } else if (specialization == "Obstetrics and Gynaecology") {
            String[] d = {"Dr.Anaisha","Dr.Vihana","Dr.Ishaani","Dr.Aadira","Dr.Aarna","Dr.Kriva","Dr.Ruhaani","Dr.Sharanya","Dr.Navisha","Dr.Ayra","Dr.Saanjh","Dr.Mayra","Dr.Shruti","Dr.Rhea","Dr.Anaya"};
            return d;

        } else if (specialization == "Oncology") {
            String[] d = {"Dr.Abeer","Dr.Krishiv","Dr.Aadvik","Dr.Samarit","Dr.Riaan","Dr.Vanya","Dr.Aarohi","Dr.Nakul","Dr.Tvesa","Dr.Raghav","Dr.Zara","Dr.Ayra","Dr.Ishanvi","Dr.Kriva","Dr.Rehan"};
            return d;

        } else if (specialization == "Ophthalmology") {
            String[] d = {"Dr.Zavian","Dr.Akira","Dr.Vedansh","Dr.Ishaani","Dr.Rudvik","Dr.Saanika","Dr.Abeer","Dr.Yashika","Dr.Tarush","Dr.Aadira","Dr.Krivan","Dr.Shruti","Dr.Ronav","Dr.Mira","Dr.Ayden"};
            return d;

        } else if (specialization == "Organ Transplant") {
            String[] d = {"Dr.Rudra","Dr.Ayaan","Dr.Navya","Dr.Tanvi","Dr.Dev","Dr.Ishita","Dr.Kiara","Dr.Mihika","Dr.Vivan","Dr.Saanvi","Dr.Reyansh","Dr.Aarav","Dr.Myra","Dr.Abeer","Dr.Tara"};
            return d;

        } else if (specialization == "Orthopaedics") {
            String[] d = {"Dr.Kashvi","Dr.Ahan","Dr.Mridul","Dr.Kavish","Dr.Tisha","Dr.Rishaan","Dr.Sanya","Dr.Ishan","Dr.Vaishnavi","Dr.Suhani","Dr.Daksh","Dr.Aarna","Dr.Keshav","Dr.Aadya","Dr.Viraj"};
            return d;

        } else if (specialization == "Paediatrics") {
            String[] d = {"Dr.Aryan","Dr.Mysha","Dr.Rudransh","Dr.Anaya","Dr.Kiaan","Dr.Ritika","Dr.Athira","Dr.Vedika","Dr.Abeer","Dr.Tanish","Dr.Saisha","Dr.Yug","Dr.Anaisha","Dr.Rishita","Dr.Hridhaan"};
            return d;

        } else if (specialization == "Physiotherapy and Rehabilitation") {
            String[] d = {"Dr.Abeer","Dr.Shraya","Dr.Krivan","Dr.Aadira","Dr.Navisha","Dr.Rudvik","Dr.Saisha","Dr.Vedika","Dr.Tvesa","Dr.Yatin","Dr.Aadvik","Dr.Ivaan","Dr.Suhani","Dr.Raghav","Dr.Ayra"};
            return d;

        } else if (specialization == "Plastic and Reconstructive Surgery") {
            String[] d = {"Dr.Kiara","Dr.Mihika","Dr.Rudra","Dr.Tanvi","Dr.Aarav","Dr.Ishita","Dr.Dev","Dr.Ayaan","Dr.Navya","Dr.Saanvi","Dr.Reyansh","Dr.Myra","Dr.Vivan","Dr.Abeer","Dr.Tara"};
            return d;

        } else if (specialization == "Pulmonology") {
            String[] d = {"Dr.Zaid","Dr.Mitali","Dr.Avir","Dr.Kavya","Dr.Sarthak","Dr.Amira","Dr.Vivan","Dr.Navisha","Dr.Abhira","Dr.Yatin","Dr.Iraaya","Dr.Ayush","Dr.Samaira","Dr.Krithik","Dr.Rachit"};
            return d;

        } else if (specialization == "Radiology") {
            String[] d = {"Dr.Aadi","Dr.Swara","Dr.Tanmay","Dr.Mahira","Dr.Ruhan","Dr.Aarna","Dr.Iva","Dr.Samarit","Dr.Nirvaan","Dr.Vihana","Dr.Abeer","Dr.Krishiv","Dr.Ruhaani","Dr.Devansh","Dr.Sharanya"};
            return d;

        } else if (specialization == "Rheumatology") {
            String[] d = {"Dr.Avyan","Dr.Siya","Dr.Darsh","Dr.Naira","Dr.Yashvi","Dr.Aarush","Dr.Pihu","Dr.Zivaan","Dr.Aanya","Dr.Ivaan","Dr.Tara","Dr.Ronav","Dr.Sarika","Dr.Devika","Dr.Samar"};
            return d;

        } else if (specialization == "Support Specialties") {
            String[] d = {"Dr.Abeer","Dr.Navya","Dr.Rudra","Dr.Kiara","Dr.Mihika","Dr.Vivan","Dr.Saanvi","Dr.Ayaan","Dr.Reyansh","Dr.Tanvi","Dr.Dev","Dr.Ishita","Dr.Aarav","Dr.Myra","Dr.Tara"};
            return d;

        } else if (specialization == "Thoracic Surgery") {
            String[] d = {"Dr.Ritik","Dr.Amara","Dr.Samar","Dr.Ira","Dr.Krivan","Dr.Tara","Dr.Abeer","Dr.Shraya","Dr.Zivaan","Dr.Anika","Dr.Devansh","Dr.Kavish","Dr.Aadhya","Dr.Ruhan","Dr.Mira"};
            return d;

        } else if (specialization == "Transfusion Medicine") {
            String[] d = {"Dr.Ayaan","Dr.Shravya","Dr.Rishaan","Dr.Kiara","Dr.Aarohi","Dr.Devika","Dr.Keshav","Dr.Mehar","Dr.Ronav","Dr.Anaya","Dr.Tarush","Dr.Athira","Dr.Rachit","Dr.Saanjh","Dr.Kiaan"};
            return d;

        } else if (specialization == "Urology") {
            String[] d = {"Dr.Zara","Dr.Aadvik","Dr.Ishanvi","Dr.Kriva","Dr.Rehan","Dr.Saanjh","Dr.Ayra","Dr.Riaan","Dr.Vanya","Dr.Aarohi","Dr.Shravan","Dr.Mayra","Dr.Nakul","Dr.Tvesa","Dr.Raghav"};
            return d;

        } else if (specialization == "Endocrine Surgery") {
            String[] d = {"Dr.Kashvi","Dr.Ahan","Dr.Mridul","Dr.Kavish","Dr.Tisha","Dr.Rishaan","Dr.Sanya","Dr.Ishan","Dr.Vaishnavi","Dr.Suhani","Dr.Daksh","Dr.Aarna","Dr.Keshav","Dr.Aadya","Dr.Viraj"};
            return d;

        } else if (specialization == "Vascular Surgery") {
            String[] d = {"Dr.Abeer","Dr.Shraya","Dr.Krivan","Dr.Aadira","Dr.Navisha","Dr.Rudvik","Dr.Saisha","Dr.Vedika","Dr.Tvesa","Dr.Yatin","Dr.Aadvik","Dr.Ivaan","Dr.Suhani","Dr.Raghav","Dr.Ayra"};
            return d;

        } else if (specialization == "Liver Transplant and Hepatobiliary Sciences") {
            String[] d = {"Dr.Zaid","Dr.Mitali","Dr.Avir","Dr.Kavya","Dr.Sarthak","Dr.Amira","Dr.Vivan","Dr.Navisha","Dr.Abhira","Dr.Yatin","Dr.Iraaya","Dr.Ayush","Dr.Samaira","Dr.Krithik","Dr.Rachit"};
            return d;

        } else if (specialization == "Palliative Medicine") {
            String[] d = {"Dr.Aadi","Dr.Swara","Dr.Tanmay","Dr.Mahira","Dr.Ruhan","Dr.Aarna","Dr.Iva","Dr.Samarit","Dr.Nirvaan","Dr.Vihana","Dr.Abeer","Dr.Krishiv","Dr.Ruhaani","Dr.Devansh","Dr.Sharanya"};
            return d;

        } else if (specialization == "Medical Genetics") {
            String[] d = {"Dr.Avyan","Dr.Siya","Dr.Darsh","Dr.Naira","Dr.Yashvi","Dr.Aarush","Dr.Pihu","Dr.Zivaan","Dr.Aanya","Dr.Ivaan","Dr.Tara","Dr.Ronav","Dr.Sarika","Dr.Devika","Dr.Samar"};
            return d;

        } else if (specialization == "Pain and Palliative Medicine") {
            String[] d = {"Dr.Zavian","Dr.Akira","Dr.Vedansh","Dr.Ishaani","Dr.Rudvik","Dr.Saanika","Dr.Abeer","Dr.Yashika","Dr.Tarush","Dr.Aadira","Dr.Krivan","Dr.Shruti","Dr.Ronav","Dr.Mira","Dr.Ayden"};
            return d;

        } else if (specialization == "Geriatric Medicine") {
            String[] d = {"Dr.Rudra","Dr.Ayaan","Dr.Navya","Dr.Tanvi","Dr.Dev","Dr.Ishita","Dr.Kiara","Dr.Mihika","Dr.Vivan","Dr.Saanvi","Dr.Reyansh","Dr.Aarav","Dr.Myra","Dr.Abeer","Dr.Tara"};
            return d;

        } else if (specialization == "Critical Care") {
            String[] d = {"Dr.Abeer","Dr.Krivan","Dr.Sharvi","Dr.Rudvik","Dr.Aadvik","Dr.Navisha","Dr.Saisha","Dr.Vedika","Dr.Abeer","Dr.Tvesa","Dr.Yatin","Dr.Raghav","Dr.Ayra","Dr.Ivaan","Dr.Suhani"};
            return d;

        } else if (specialization == "Nuclear Medicine") {
            String[] d = {"Dr.Kiara","Dr.Mihika","Dr.Rudra","Dr.Tanvi","Dr.Aarav","Dr.Ishita","Dr.Dev","Dr.Ayaan","Dr.Navya","Dr.Saanvi","Dr.Reyansh","Dr.Myra","Dr.Vivan","Dr.Abeer","Dr.Tara"};
            return d;

        } else {
            System.out.println(specialization + " not found");
        }

        return null;
    }

    public static void getDoctors(String[] doctors) {
        System.out.println("Fetching doctors...");
        System.out.println("--------------------------------");
        if (doctors != null) {
            for (String doctor : doctors) {
                System.out.println(doctor);
            }
        }
        System.out.println("--------------------------------");
    }
}