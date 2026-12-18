import {auth, signIn} from "@/auth";
import {Button} from "@primereact/ui/button";
import {logout} from "@/app/actions/logout";

export default async function AuthButtons() {
    const session = await auth();
    if(session?.user){
        return (
            <form className="flex items-center gap-4"
                  action={logout}>
                <span>{session.user.name ?? session.user.email}</span>
                <Button type="submit" severity="secondary">Wyloguj</Button>
            </form>
        );
    }
    return (
        <div className="flex gap-4">
            <form
                action={async () => {
                    "use server";
                    await signIn("keycloak", { redirectTo: "/"});
                }}
            >
                <Button type="submit">Zaloguj</Button>
            </form>
            <form
                action={async () => {
                    "use server";
                    await signIn("keycloak", { redirectTo: "/"}, { prompt: "create"});
                }}
            >
                <Button type="submit" variant="outlined">Zarejestruj się</Button>
            </form>
        </div>
    );
}