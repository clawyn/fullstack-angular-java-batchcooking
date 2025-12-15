export interface CustomPage<T> {
  results: T[];
  totalPages: number;
  currentPage: number;
}
