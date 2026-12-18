import { Button } from "@primereact/ui/button"

export default function Home() {
  return (
    <div className="flex flex-col flex-1 bg-background">
      <h1>Sprawdź cenę skupu w Łodzi</h1>
      <div className="flex gap-4" >
        <Button>Zobacz ceny</Button>
        <Button severity={"secondary"}>Sprawdź historie Produktu</Button>
        <Button className="w-64">Zapisz skup</Button>
      </div>
    </div>
  );
}
