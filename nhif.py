class Patient:
    def __init__(self, name, policy_number):
        self.name= name
        self.policy_number= policy_number

    def calculate_claim(self, amount):
            payment= amount* 0.10
            claim= amount- payment
            return claim
        
patient_name = input("Enter patient name: ")
policy_num = int(input("Enter policy number: "))

patient = Patient(patient_name, policy_num)

amount = float(input("Enter bill amount: "))
amount_paid = patient.calculate_claim(amount)

print(f"Patient: {patient.name}")
print(f"Policy Number: {patient.policy_number}")
print(f"NHIF will pay: {amount_paid}")