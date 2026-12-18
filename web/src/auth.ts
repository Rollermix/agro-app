import NextAuth from "next-auth";
import Keycloak from "next-auth/providers/keycloak";

declare module "next-auth"{
    interface Session {
        roles: string[];
    }
}

function readRoles(accessToken?: string): string[]{
    if(!accessToken){
        return [];
    }
    const payload = JSON.parse(
        Buffer.from(accessToken.split('.')[1], 'base64url').toString("utf8"),
    );

    return payload.realm_access?.roles ?? [];

}

export const {handlers, auth, signIn, signOut} = NextAuth({
    providers:[Keycloak],
    callbacks: {
        jwt({token,account}){
            if(account){
                token.idToken = account.id_token;
                token.roles = readRoles(account.access_token);
            }
            return token;
        },
        session({session,token}){
            session.roles = token.roles as string [] | undefined ?? [];
            return session;
        },
    }
});