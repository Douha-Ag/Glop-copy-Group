import { useEffect, useState,type FormEvent } from 'react'

type Shop = {
  id: string
  name: string
  address: string
  openingHours: string
}
type Product = {
  id: string
  name: string
  description: string
  price: number
  stock: number
  shop: { id: string; name: string }
}

export default function MerchantSpace() {
  const [shops, setShops] = useState<Shop[]>([])
  const [editingId, setEditingId] = useState('')
  const [shopId, setShopId] = useState('')
  const [products, setProducts] = useState<Product[]>([])
  const [name, setName] = useState('')
  const [description, setDescription] = useState('')
  const [price, setPrice] = useState('')
  const [stock, setStock] = useState('')

  useEffect(() => {
    fetch('/api/shops')
      .then(response => response.json())
      .then(setShops)
  }, [])

  function loadProducts() {
    fetch('/api/products')
      .then(response => response.json())
      .then(setProducts)
  }

  useEffect(loadProducts, [])

  const myProducts = products.filter(p => p.shop.id === shopId)

    function resetForm() {
    setName('')
    setDescription('')
    setPrice('')
    setStock('')
    setEditingId('')
  }

  function saveProduct(e: FormEvent) {
    e.preventDefault()
    const url = editingId ? `/api/products/${editingId}` : '/api/products'
    const method = editingId ? 'PUT' : 'POST'
    fetch(url, {
      method,
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({
        name,
        description,
        price: Number(price),
        stock: Number(stock),
        shop: { id: shopId }
      })
    }).then(() => {
      resetForm()
      loadProducts()
    })
  }

  function editProduct(p: Product) {
    setEditingId(p.id)
    setName(p.name)
    setDescription(p.description)
    setPrice(String(p.price))
    setStock(String(p.stock))
  }

  function deleteProduct(id: string) {
    if (!confirm('Supprimer ce produit ?')) return
    fetch(`/api/products/${id}`, { method: 'DELETE' })
      .then(loadProducts)
  }


  return (
    <div>
      <h2>Espace commerçant</h2>

      <label>
        Mon magasin :{' '}
        <select value={shopId} onChange={e => setShopId(e.target.value)}>
          <option value="">-- Choisir --</option>
          {shops.map(shop => (
            <option key={shop.id} value={shop.id}>{shop.name}</option>
          ))}
        </select>
      </label>

      {shopId && (
        <>
          <h3>{editingId ? 'Modifier le produit' : 'Ajouter un produit'}</h3>
          <form onSubmit={saveProduct}>
            <input placeholder="Nom" value={name} onChange={e => setName(e.target.value)} required />{' '}
            <input placeholder="Description" value={description} onChange={e => setDescription(e.target.value)} />{' '}
            <input type="number" step="0.01" min="0" placeholder="Prix" value={price} onChange={e => setPrice(e.target.value)} required />{' '}
            <input type="number" min="0" placeholder="Stock" value={stock} onChange={e => setStock(e.target.value)} required />{' '}
            <button type="submit">{editingId ? 'Enregistrer' : 'Ajouter'}</button>{' '}
            {editingId && <button type="button" onClick={resetForm}>Annuler</button>}
          </form>

          <h3>Mes produits</h3>
          <ul>
            {myProducts.map(p => (
              <li key={p.id}>
                <strong>{p.name}</strong> – {p.price} € (stock : {p.stock}){' '}
                <button onClick={() => editProduct(p)}>Modifier</button>{' '}
                <button onClick={() => deleteProduct(p.id)}>Supprimer</button>
              </li>
            ))}
          </ul>
        </>
      )}
    </div>
  )
}

  