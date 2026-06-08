const btnZero = document.getElementById("btnZero");
const btnOne = document.getElementById("btnOne");
const btnTwo = document.getElementById("btnTwo");
const btnThree = document.getElementById("btnThree");
const btnFour = document.getElementById("btnFour");
const btnFive = document.getElementById("btnFive");
const btnSix = document.getElementById("btnSix");
const btnSeven = document.getElementById("btnSeven");
const btnEight = document.getElementById("btnEight");
const btnNine = document.getElementById("btnNine");
const btnClean = document.getElementById("btnClean");
const txtCode = document.getElementById("txtCode");
const btnEnter = document.getElementById("btnEnter");
const txtAnswer = document.getElementById("txtAnswer");

btnEnter.addEventListener('click', () => {
	let sku = txtAnswer.value;
	let answer = txtCode.value;
	if (sku == answer){
		alert("Codigo correcto");
		location.reload();
	} else {
		alert(`Código incorecto, el código es ${sku}`);
		location.reload();
	}
})

btnClean.addEventListener('click', ()=> {
	txtCode.value = "";
})

btnZero.addEventListener('click', () => {
	txtCode.value += "0";
})

btnOne.addEventListener('click', () => {
	txtCode.value += "1";
})

btnTwo.addEventListener('click', () => {
	txtCode.value += "2";
})

btnThree.addEventListener('click', () => {
	txtCode.value += "3";
})

btnFour.addEventListener('click', () => {
	txtCode.value += "4";
})

btnFive.addEventListener('click', () => {
	txtCode.value += "5";
})

btnSix.addEventListener('click', () => {
	txtCode.value += "6";
})

btnSeven.addEventListener('click', () => {
	txtCode.value += "7";
})

btnEight.addEventListener('click', () => {
	txtCode.value += "8";
})

btnNine.addEventListener('click', () => {
	txtCode.value += "9";
})