require('dotenv').config()
const express = require('express')
const cors = require('cors')
const multer = require('multer')
const fs = require('fs')
const axios = require('axios')

if (!fs.existsSync('uploads')) fs.mkdirSync('uploads')

const app = express()
app.use(cors())
app.use(express.json())

const upload = multer({ dest: 'uploads/' })

app.get('/health', (req, res) => {
  res.json({ ok: true })
})

app.post('/upload', upload.single('file'), (req, res) => {
  if (!req.file) return res.status(400).json({ ok: false, error: 'no file' })
  res.json({ ok: true, filename: req.file.filename, original: req.file.originalname })
})

app.post('/sendMessage', async (req, res) => {
  try {
    const token = process.env.BOT_TOKEN
    if (!token) return res.status(500).json({ ok: false, error: 'BOT_TOKEN missing' })
    const chatId = req.body.chat_id || process.env.TELEGRAM_CHAT_ID
    const text = req.body.text || ''
    const url = `https://api.telegram.org/bot${token}/sendMessage`
    const r = await axios.post(url, { chat_id: chatId, text })
    res.json({ ok: true, result: r.data })
  } catch (e) {
    res.status(500).json({ ok: false, error: e.message })
  }
})

const port = process.env.PORT || 3000
app.listen(port, () => {
  console.log(`Server running on http://localhost:${port}`)
})
