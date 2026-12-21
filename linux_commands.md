# Linux Basic Commands Cheat Sheet

## 1. Navigation

| Command | Description | Example |
|---|---|---|
| `pwd` | Show current directory | `pwd` |
| `ls` | List files and directories | `ls` |
| `ls -la` | Show all files with details | `ls -la` |
| `cd` | Change directory | `cd Documents` |
| `cd ..` | Go to parent directory | `cd ..` |
| `cd ~` | Go to home directory | `cd ~` |
| `cd /` | Go to root directory | `cd /` |
| `cd -` | Return to previous directory | `cd -` |

## 2. Create Files and Directories

| Command | Description | Example |
|---|---|---|
| `mkdir` | Create directory | `mkdir Projects` |
| `mkdir -p` | Create nested directories | `mkdir -p Projects/Linux` |
| `touch` | Create empty file | `touch notes.txt` |
| `nano` | Create or edit file | `nano notes.txt` |
| `echo` | Write text to file | `echo "Hello" > notes.txt` |

## 3. Copy, Move and Rename

| Command | Description | Example |
|---|---|---|
| `cp` | Copy file | `cp file1.txt file2.txt` |
| `cp -r` | Copy directory | `cp -r Projects Backup` |
| `mv` | Move file | `mv file.txt Documents/` |
| `mv` | Rename file | `mv old.txt new.txt` |
| `mv` | Move to parent directory | `mv file.txt ..` |

## 4. Delete Files and Directories

| Command | Description | Example |
|---|---|---|
| `rm` | Delete file | `rm file.txt` |
| `rm -r` | Delete directory and contents | `rm -r Projects` |
| `rmdir` | Delete empty directory | `rmdir Projects` |

WARNING: Be careful with rm. Deleted files normally cannot be recovered easily.

## 5. Read and Search Files

| Command | Description | Example |
|---|---|---|
| `cat` | Display file contents | `cat notes.txt` |
| `less` | Read large files | `less notes.txt` |
| `head` | Display first 10 lines | `head notes.txt` |
| `tail` | Display last 10 lines | `tail notes.txt` |
| `tail -f` | Monitor file changes | `tail -f logfile.txt` |
| `grep` | Search text inside a file | `grep "Linux" notes.txt` |
| `find` | Find files by name | `find . -name "*.txt"` |

## 6. Permissions and Ownership

| Command | Description | Example |
|---|---|---|
| `chmod` | Change permissions | `chmod 755 script.sh` |
| `chmod +x` | Make file executable | `chmod +x script.sh` |
| `chown` | Change ownership | `sudo chown user:user file.txt` |
| `ls -l` | Display permissions | `ls -l` |
| `sudo` | Execute as administrator | `sudo apt update` |

## 7. System Information

| Command | Description | Example |
|---|---|---|
| `whoami` | Show current username | `whoami` |
| `hostname` | Show computer name | `hostname` |
| `date` | Show current date and time | `date` |
| `history` | Show command history | `history` |
| `clear` | Clear terminal | `clear` |
| `df -h` | Show disk space | `df -h` |
| `du -sh` | Show directory size | `du -sh Downloads/` |
| `free -h` | Show memory usage | `free -h` |

## 8. Important Linux Paths

| Path | Description |
|---|---|
| `/` | Root directory |
| `/home` | User home directories |
| `~` | Current user's home directory |
| `/root` | Root user's home directory |
| `/etc` | System configuration |
| `/var` | Logs and variable data |
| `/tmp` | Temporary files |
| `/usr` | Applications and utilities |
| `.` | Current directory |
| `..` | Parent directory |

## 9. Understanding Linux Paths

| Command | Meaning |
|---|---|
| `cp file.txt Backup/` | Copy file into Backup directory |
| `mv file.txt Backup/` | Move file into Backup directory |
| `mv file.txt Backup` | Move or rename depending on destination |
| `mv file.txt /Backup` | Move to absolute path /Backup |
| `mkdir Backup` | Create Backup directory |
| `cd Backup` | Enter Backup directory |
| `cd /Backup` | Enter Backup directory from root |

Remember:

- `/Backup` starts from the root directory.
- `Backup` refers to the current directory.
- `../Backup` refers to a directory inside the parent directory.
- `~/Backup` refers to a directory inside your home directory.

## 10. Practice Commands

```bash
# Check current location
pwd

# Create directory
mkdir LinuxPractice

# Enter directory
cd LinuxPractice

# Create files
touch file1.txt file2.txt

# Write text into a file
echo "Learning Linux" > file1.txt

# Read file
cat file1.txt

# Copy file
cp file1.txt backup.txt

# Create backup directory
mkdir Backup

# Move backup into directory
mv backup.txt Backup/

# List directory contents
ls -la

# Show directory structure
ls -R

# Return to home
cd ~
