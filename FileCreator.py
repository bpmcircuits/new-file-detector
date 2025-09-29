import argparse
import random
import string
import os


def generate_random_filename(length=10):
    letters = string.ascii_letters + string.digits
    return ''.join(random.choice(letters) for _ in range(length)) + '.txt'


def create_files(num_files):
    input_dir = "data/input"
    os.makedirs(input_dir, exist_ok=True)

    for i in range(num_files):
        filename = generate_random_filename()
        file_path = os.path.join(input_dir, filename)
        with open(file_path, 'w') as f:
            f.write(f"This is file {i + 1}")
        print(f"Created file: {file_path}")


if __name__ == "__main__":
    parser = argparse.ArgumentParser(description='Create text files with random names')
    parser.add_argument('num_files', type=int, help='Number of files to create')
    args = parser.parse_args()

    create_files(args.num_files)
