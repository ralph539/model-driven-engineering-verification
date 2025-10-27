# 🧩 Model-Driven Engineering Verification

This project implements a complete **Model-Driven Engineering (MDE)** workflow using the Eclipse Modeling Framework (EMF).  
It covers the full chain from **metamodeling** and **model transformations** to **graphical/textual editors**, **simulation**, and **formal verification** using **ATL**, **Acceleo**, **Sirius**, and **Xtext**.

---

## 🔍 Project Structure

- `src/`: Transformation and validation source files  
  &nbsp;&nbsp;&nbsp;&nbsp;- `transformations/`: ATL (M2M) and Acceleo (M2T) transformations  
  &nbsp;&nbsp;&nbsp;&nbsp;- `simplepdl_validation/`: Model validation utilities  
  &nbsp;&nbsp;&nbsp;&nbsp;- `petrinet_validation/`: PetriNet validation rules  

- `models/`: Ecore metamodels and generated `.xmi` / `.net` instances  
- `editors/`:  
  &nbsp;&nbsp;&nbsp;&nbsp;- `simplePDL.odesign`: Sirius graphical editor  
  &nbsp;&nbsp;&nbsp;&nbsp;- `PDL1.xtext`: Xtext grammar for textual DSL  
  &nbsp;&nbsp;&nbsp;&nbsp;- `screenshots/`: Sirius and Xtext interface captures  

- `results/`: Generated files from Acceleo and ATL transformations  
  &nbsp;&nbsp;&nbsp;&nbsp;- HTML visualizations, LTL verification formulas, and PetriNet exports  

- `reports/`: Final project reports (French and English)  
- `workspace/`: Complete Eclipse workspace containing all modeling subprojects  

---

## 🧠 Implemented Features

- **Metamodeling:** Definition of `SimplePDL`, `PetriNet`, and `PDL1` metamodels  
- **Model Transformations (M2M):**  
  - `SimplePDL2PetriNet.atl` – Convert process models to Petri Nets  
  - `PDL1toSimplePDL.atl` – Map textual DSL to EMF-compliant SimplePDL  

- **Model-to-Text (M2T):**  
  - `toHTML.mtl`, `toDOT.mtl`, `PetriNet2Tina.mtl` – Generate HTML, DOT, and TINA outputs  

- **Verification:**  
  - `toLTLInvariants.mtl`, `ToLTLTerminaison.mtl` – Generate LTL formulas for invariants and termination  
  - Integration with **TINA** for Petri Net simulation and state analysis  

- **Graphical and Textual Editors:**  
  - **Sirius** for visual model editing  
  - **Xtext** for domain-specific language (PDL1)  

---

## 📸 Screenshots

- `sirius_palette.png`: Custom modeling palette  
- `sirius_view.png`: SimplePDL process diagram  
- `xtext_example.png`: PDL1 textual model editor  
- `graphviz.png`: PetriNet DOT visualization  
- `tina.png`: PetriNet loaded in TINA for simulation  

---

## 🛠️ Technologies Used

- **Eclipse EMF (Ecore)** – Metamodeling framework  
- **ATL** – Model-to-Model transformations  
- **Acceleo** – Model-to-Text generation  
- **Xtext** – DSL design and code generation  
- **Sirius** – Graphical modeling and palette creation  
- **TINA / Graphviz** – Petri Net visualization and analysis  
- **LTL (Linear Temporal Logic)** – Model property verification  

---

## 📄 Reports

- 🇫🇷 French report: [`reports/Rapport.pdf`](reports/Rapport.pdf)  
- 🇬🇧 English report: [`reports/Report.pdf`](reports/Report.pdf)

---

## 🧩 Author

**Ralph Khairallah**  
ENSEEIHT 2025–2026  


