export type PurchasePoint = {
    purchasePointId: number;
    name: string;
    city: string;
    address: string | null;
    postalCode: string | null;
    voivodeship: string;
    phoneNumber: string | null;
    active: boolean;
};