"use client"
import {useQuery} from "@tanstack/react-query";
import type {PurchasePoint} from "@/types/purchasePoint";
async function fetchPurchasePoints(): Promise<PurchasePoint[]>{
    const response = await fetch("api/purchase-points");
    if(!response.ok){
        throw new Error("Nie udało się pobrać skupów");
    }
    return response.json();
}

export default function PurchasePointList(){
    const {data, isPending, isError} = useQuery({
        queryKey: ["purchase-points"],
        queryFn: fetchPurchasePoints,
    });

    if(isPending) return <p>Ładowanie skupów...</p>;
    if(isError) return <p>Nie udało się pobrać skupów. Spróbuj później.</p>;
    if(data.length=== 0) return <p>Nie ma jeszcze żadnych skupów</p>;

    return (
        <ul className="flex flex-col gap-2">
            {
                data.map((point) => (
                    <li key={point.purchasePointId} className="rounded border p-4">
                        <h3 className="font-semibold">{point.name}</h3>
                        <p>{point.city}, woj. {point.voivodeship}</p>
                    </li>
                ))
            }
        </ul>
    );
}