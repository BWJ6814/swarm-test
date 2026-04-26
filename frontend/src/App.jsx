import { useState } from 'react'

function App() {
  const [diagnoseResult, setDiagnoseResult] = useState(null)
  const [history, setHistory] = useState([])

  const handleDiagnose = async () => {
    try {
      const response = await fetch('http://192.168.0.9:8080/api/diagnose')
      const data = await response.json()
      setDiagnoseResult(data)
    } catch (error) {
      console.error('Error:', error)
    }
  }

  const handleHistory = async () => {
    try {
      const response = await fetch('http://192.168.0.9:8080/api/history')
      const data = await response.json()
      setHistory(data)
    } catch (error) {
      console.error('Error:', error)
    }
  }

  return (
    <div style={{ padding: '20px' }}>
      <h1>Docker Swarm Test</h1>
      <button onClick={handleDiagnose}>AI 진단 요청</button>
      <button onClick={handleHistory} style={{ marginLeft: '10px' }}>진단 기록 보기</button>
      
      {diagnoseResult && (
        <div style={{ marginTop: '20px' }}>
          <h2>진단 결과</h2>
          <pre>{JSON.stringify(diagnoseResult, null, 2)}</pre>
        </div>
      )}
      
      {history.length > 0 && (
        <div style={{ marginTop: '20px' }}>
          <h2>진단 기록</h2>
          <ul>
            {history.map((item, index) => (
              <li key={index}>
                <strong>ID:</strong> {item.id}, <strong>Manager:</strong> {item.managerAiResponse}, <strong>Worker:</strong> {item.workerAiResponse}, <strong>Time:</strong> {item.createdAt}
              </li>
            ))}
          </ul>
        </div>
      )}
    </div>
  )
}

export default App