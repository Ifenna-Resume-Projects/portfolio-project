import { Link } from 'react-router'

export function NotFoundPage() {
  return (
    <>
      <title>Page not found · Ifenna Ekwunife</title>
      <h1>Page not found</h1>
      <p>There is nothing at this address. <Link to="/">Go to the home page</Link></p>
    </>
  )
}
