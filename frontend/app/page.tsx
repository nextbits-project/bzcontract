import { redirect } from "next/navigation";

export default function Home() {
  //Here it will redirect to the dashboard
  redirect("/dashboard");
}
