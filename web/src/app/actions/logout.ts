"use server"

import {signOut} from "@/auth";
import {headers} from "next/headers";
import {redirect} from "next/navigation";
import { getToken } from "next-auth/jwt";


export async function logout(){
   const token = await getToken({
       req: {headers: new Headers(await headers())},
       secret: process.env.AUTH_SECRET,
   });

   await signOut({redirect: false});

   const url = new URL(
       `${process.env.AUTH_KEYCLOAK_ISSUER}/protocol/openid-connect/logout`,
   );

   url.searchParams.set("client_id", process.env.AUTH_KEYCLOAK_ID!);
   url.searchParams.set("post_logout_redirect_uri", new URL("/",process.env.APP_URL).toString());

   if(typeof token?.idToken === "string"){
       url.searchParams.set("id_token_hint", token.idToken);
   }

   redirect(url.toString());

}