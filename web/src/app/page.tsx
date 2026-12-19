import { Button } from "@primereact/ui/button"
import AuthButtons from "@/app/components/AuthButtons";
import PurchasePointList from "@/app/components/PurchasePointList";

export default function Home() {
  return (
    <div className="flex flex-col flex-1 bg-background">
        <header>
            <AuthButtons />
        </header>
        <PurchasePointList />
      <h1>Sprawdź cenę skupu w Łodzi</h1>
      <div className="flex gap-4" >
        <Button>Zobacz ceny</Button>
        <Button severity={"secondary"}>Sprawdź historie Produktu</Button>
      </div>
    </div>
  );
}
