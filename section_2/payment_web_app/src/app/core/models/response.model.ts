export interface Response<T> {
  code: number;
  description: string;
  result: T;
}
