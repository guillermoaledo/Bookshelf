import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { LibraryApiService, LibraryBook } from './library-api.service';

describe('LibraryApiService', () => {
  let service: LibraryApiService;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({ providers: [provideHttpClient(), provideHttpClientTesting()] });
    service = TestBed.inject(LibraryApiService);
    http = TestBed.inject(HttpTestingController);
  });

  afterEach(() => http.verify());

  it('should request the library from the backend', () => {
    const books = [{ id: 'entry-1', title: 'Dune' }] as LibraryBook[];

    service.getLibrary().subscribe(response => expect(response).toEqual(books));

    const request = http.expectOne('/api/library');
    expect(request.request.method).toBe('GET');
    request.flush(books);
  });
});
