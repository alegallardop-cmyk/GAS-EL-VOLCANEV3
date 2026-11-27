export const itemsMenu = [
  { href: '/', label: 'Inicio' },
  { href: '/productos', label: 'Productos' },
  { href: '/carrito', label: 'Carrito' },
  { href: '/login', label: 'Iniciar sesión', publico: true },
  { href: '/registro', label: 'Registrarse', publico: true },
  { href: '/perfil', label: 'Mi perfil', privado: true },
  { href: '/admin', label: 'Panel de control', rol: 'ADMIN' },
]
