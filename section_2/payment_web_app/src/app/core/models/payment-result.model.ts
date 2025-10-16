export interface PaymentResult {
  result: string,
  creditPaymentId: string,
  debitPaymentId: string,
  value: string,
  clientOrigin: string,
  clientDestination: string,
  keyValueDestination: string
}
