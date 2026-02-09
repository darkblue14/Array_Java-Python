MAX = 10
nim = [None] * MAX
nama = [None] * MAX
count = 0

def insert_beginning():
    global count
    if count == MAX:
        print("Array penuh!")
        return
    for i in range(count, 0, -1):
        nim[i] = nim[i-1]
        nama[i] = nama[i-1]
    nim[0] = input("Masukkan NIM: ")
    nama[0] = input("Masukkan Nama: ")
    count += 1

def insert_position():
    global count
    if count == MAX:
        print("Array penuh!")
        return
    pos = int(input(f"Posisi (0-{count}): "))
    if pos < 0 or pos > count:
        print("Posisi tidak valid!")
        return
    for i in range(count, pos, -1):
        nim[i] = nim[i-1]
        nama[i] = nama[i-1]
    nim[pos] = input("Masukkan NIM: ")
    nama[pos] = input("Masukkan Nama: ")
    count += 1

def insert_end():
    global count
    if count == MAX:
        print("Array penuh!")
        return
    nim[count] = input("Masukkan NIM: ")
    nama[count] = input("Masukkan Nama: ")
    count += 1

def delete_beginning():
    global count
    if count == 0:
        print("Data kosong!")
        return
    for i in range(count - 1):
        nim[i] = nim[i+1]
        nama[i] = nama[i+1]
    count -= 1

def delete_position():
    global count
    if count == 0:
        print("Data kosong!")
        return
    pos = int(input(f"Posisi (0-{count-1}): "))
    if pos < 0 or pos >= count:
        print("Posisi tidak valid!")
        return
    for i in range(pos, count - 1):
        nim[i] = nim[i+1]
        nama[i] = nama[i+1]
    count -= 1

def delete_end():
    global count
    if count == 0:
        print("Data kosong!")
        return
    count -= 1

def delete_first_occurrence():
    global count
    key = input("Masukkan NIM yang dihapus: ")
    pos = -1
    for i in range(count):
        if nim[i] == key:
            pos = i
            break
    if pos == -1:
        print("Data tidak ditemukan!")
        return
    for i in range(pos, count - 1):
        nim[i] = nim[i+1]
        nama[i] = nama[i+1]
    count -= 1

def show_data():
    if count == 0:
        print("Data kosong!")
        return
    for i in range(count):
        print(f"{i}. {nim[i]} - {nama[i]}")

while True:
    print("\nMENU")
    print("1. Insert at beginning")
    print("2. Insert at given position")
    print("3. Insert at end")
    print("4. Delete from beginning")
    print("5. Delete given position")
    print("6. Delete from end")
    print("7. Delete first occurrence")
    print("8. Show data")
    print("9. Exit")

    pilih = int(input("Pilih: "))

    if pilih == 1:
        insert_beginning()
    elif pilih == 2:
        insert_position()
    elif pilih == 3:
        insert_end()
    elif pilih == 4:
        delete_beginning()
    elif pilih == 5:
        delete_position()
    elif pilih == 6:
        delete_end()
    elif pilih == 7:
        delete_first_occurrence()
    elif pilih == 8:
        show_data()
    elif pilih == 9:
        break
