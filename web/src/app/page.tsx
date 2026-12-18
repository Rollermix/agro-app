import { Button } from "@primereact/ui/button"
import AuthButtons from "@/app/components/AuthButtons";

export default function Home() {
  return (
    <div className="flex flex-col flex-1 bg-background">
        <header>
            <AuthButtons />
        </header>
      <h1>Sprawdź cenę skupu w Łodzi</h1>
      <div className="flex gap-4" >
        <Button>Zobacz ceny</Button>
        <Button severity={"secondary"}>Sprawdź historie Produktu</Button>
      </div>
    </div>
  );
}
