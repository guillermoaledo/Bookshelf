import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';

export type ReadingStatus = 'WANT_TO_READ' | 'READING' | 'FINISHED';

export interface LibraryBook {
  id: string;
  bookId: string;
  title: string;
  authors: string[];
  isbn: string | null;
  description: string | null;
  coverUrl: string | null;
  publishedYear: number | null;
  pageCount: number | null;
  status: ReadingStatus;
  currentPage: number;
  addedAt: string;
}

@Injectable({ providedIn: 'root' })
export class LibraryApiService {
  private readonly http = inject(HttpClient);

  getLibrary(): Observable<LibraryBook[]> {
    return this.http.get<LibraryBook[]>('/api/library');
  }
}
