def calculate_claim(amount):
    copayment=amount*0.10
    return amount-copayment

patient_name=input("Enter patient name: ")
policy_num=input("Enter the Policy Number: ")
bill_amount=float(input("Enter the Bill: "))

amount= calculate_claim(bill_amount)

print(f"{patient_name}")
print(f"{policy_num}")
print(f"NHIF pay {amount}")