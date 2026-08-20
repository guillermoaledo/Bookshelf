import { ChangeDetectionStrategy, Component, OnInit, inject, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { finalize } from 'rxjs';
import { LibraryApiService, LibraryBook, ReadingStatus } from '../../core/library-api.service';

@Component({
  selector: 'app-library',
  imports: [RouterLink],
  templateUrl: './library.html',
  styleUrls: ['../shared-page.scss', './library.scss'],
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class Library implements OnInit {
  private readonly libraryApi = inject(LibraryApiService);

  readonly books = signal<LibraryBook[]>([]);
  readonly loading = signal(true);
  readonly error = signal(false);

  ngOnInit(): void {
    this.loadLibrary();
  }

  loadLibrary(): void {
    this.loading.set(true);
    this.error.set(false);
    this.libraryApi.getLibrary()
      .pipe(finalize(() => this.loading.set(false)))
      .subscribe({
        next: books => this.books.set(books),
        error: () => this.error.set(true)
      });
  }

  statusLabel(status: ReadingStatus): string {
    return { WANT_TO_READ: 'Pendiente', READING: 'Leyendo', FINISHED: 'Terminado' }[status];
  }
}
