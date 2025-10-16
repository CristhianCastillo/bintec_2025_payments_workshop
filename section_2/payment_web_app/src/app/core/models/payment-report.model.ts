import { PaymentResult } from "./payment-result.model";

export interface PaymentReport {
  sessionId: string;
  reportPercentage: number;
  message: string;
  paymentResult: PaymentResult;
}
