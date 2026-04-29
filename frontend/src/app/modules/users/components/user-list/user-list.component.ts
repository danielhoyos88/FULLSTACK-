import { Component, OnInit, ViewChild, ElementRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { User } from '../../models/user.model';
import { UserService } from '../../services/user.service';

@Component({
  selector: 'app-user-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './user-list.component.html',
  styleUrl: './user-list.component.css'
})
export class UserListComponent implements OnInit {
  employees: User[] = [];
  isLoading = false;
  errorMessage = '';
  successMessage = '';
  isEditing = false;
  showForm = false;
  isUploading = false;
  photoApplied = false;

  @ViewChild('fileInput') fileInput!: ElementRef<HTMLInputElement>;

  formUser: User = this.getEmpty();

  constructor(private userService: UserService) {}

  ngOnInit(): void {
    this.load();
  }

  getEmpty(): User {
    return { firstName: '', lastName: '', email: '', phone: '', role: 'Empleado', status: 'Activo', position: '', photoUrl: '' };
  }

  load(): void {
    this.isLoading = true;
    this.errorMessage = '';
    this.userService.getAll().subscribe({
      next: (data) => { this.employees = data; this.isLoading = false; },
      error: () => { this.errorMessage = 'No se pudo conectar con el servidor.'; this.isLoading = false; }
    });
  }

  openForm(): void {
    this.formUser = this.getEmpty();
    this.isEditing = false;
    this.showForm = true;
    this.errorMessage = '';
    this.successMessage = '';
  }

  editEmployee(emp: User): void {
    this.formUser = { ...emp };
    this.isEditing = true;
    this.showForm = true;
    this.errorMessage = '';
    this.successMessage = '';
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    if (!input.files?.length) return;
    const file = input.files[0];
    const reader = new FileReader();
    reader.onload = () => {
      this.formUser.photoUrl = reader.result as string;
      this.photoApplied = true;
      setTimeout(() => this.photoApplied = false, 3000);
    };
    reader.readAsDataURL(file);
  }

  applyUrl(): void {
    if (!this.formUser.photoUrl.trim()) {
      this.errorMessage = 'Ingresa una URL válida.';
      return;
    }
    this.photoApplied = true;
    setTimeout(() => this.photoApplied = false, 3000);
  }

  triggerFileInput(): void {
    this.fileInput.nativeElement.click();
  }

  save(): void {
    if (!this.formUser.firstName.trim() || !this.formUser.lastName.trim() || !this.formUser.email.trim() || !this.formUser.position.trim()) {
      this.errorMessage = 'Completa todos los campos obligatorios.';
      return;
    }
    this.errorMessage = '';

    if (this.isEditing && this.formUser.id) {
      this.userService.update(this.formUser.id, this.formUser).subscribe({
        next: () => { this.successMessage = 'Empleado actualizado.'; this.showForm = false; this.load(); },
        error: (e) => { this.errorMessage = e?.error?.message || 'Error al actualizar.'; }
      });
    } else {
      this.userService.create(this.formUser).subscribe({
        next: () => { this.successMessage = 'Empleado registrado.'; this.showForm = false; this.load(); },
        error: (e) => { this.errorMessage = e?.error?.message || 'Error al registrar.'; }
      });
    }
  }

  delete(id?: number): void {
    if (!id || !confirm('¿Eliminar este empleado?')) return;
    this.userService.delete(id).subscribe({
      next: () => { this.successMessage = 'Empleado eliminado.'; this.load(); },
      error: () => { this.errorMessage = 'Error al eliminar.'; }
    });
  }

  cancel(): void {
    this.showForm = false;
    this.errorMessage = '';
  }

  getInitials(emp: User): string {
    return (emp.firstName.charAt(0) + emp.lastName.charAt(0)).toUpperCase();
  }

  getRoleBadgeClass(role: string): string {
    const map: Record<string, string> = { 'Administrador': 'badge-admin', 'Empleado': 'badge-emp', 'Gerente': 'badge-ger' };
    return map[role] || 'badge-emp';
  }
}
