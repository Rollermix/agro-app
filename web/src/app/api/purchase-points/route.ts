export async function GET() {
    try {
        const response = await fetch(`${process.env.PRICE_SERVICE_URL}/api/v1/purchase-points`);
        if(!response.ok){
            return Response.json({message: "Nie udało się pobrać skupów"}, {status:502});
        }
        return Response.json(await response.json());
    }catch {
        return Response.json({message: "Serwis cen nie jest dostępny"}, {status:502});
    }
}