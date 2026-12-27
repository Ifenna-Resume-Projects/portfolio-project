import { Link, NavLink } from 'react-router'
import { useNavigation } from '../hooks/queries'
import { Loaded } from './Loaded'

export function NavBar() {
  const navigation = useNavigation()
  return (
    <header className="site-header">
      <nav className="container" aria-label="Main">
        <Link className="brand" to="/">Ifenna Ekwunife</Link>
        <Loaded state={navigation} what="menu">
          {(items) => (
            <ul>
              {items.map((item) => (
                <li key={item.path}>
                  <NavLink to={item.path} end={item.path === '/'}>{item.label}</NavLink>
                </li>
              ))}
            </ul>
          )}
        </Loaded>
      </nav>
    </header>
  )
}
