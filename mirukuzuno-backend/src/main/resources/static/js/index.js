let map;
let urlQuery;

window.onload = windowOnload;

function windowOnload() {

	document.getElementById("date").value = (new Date()).toJSON().substring(0, 10);
	document.getElementById("show").onclick = showOnclick
	document.getElementById("play").onclick = playOnclick
	document.getElementById("reload").onclick = reloadOnclick
	urlQuery = new URLSearchParams(window.location.search)
	showOnclick()
	reloadOnclick();

}


async function showOnclick() {

	let dialogs;
	let coordinates;
	let circle
	let marker;
	let guardCoordinateService;

	guardCoordinateService = new GuardCoordinateService();

	dialogs = new Dialogs("Mirukuzuno", "error")

	try {
		coordinates = await guardCoordinateService.getCoordinateDay(urlQuery.get("token"), document.getElementById("date").value)

		if (coordinates.length >= 1) {

			if (map != undefined && map != null) {
				map.off();
				map.remove()
			}
			map = L.map('map').setView([coordinates[0].lat, coordinates[0].lng], 18);




			L.tileLayer('https://tile.openstreetmap.org/{z}/{x}/{y}.png', {
				maxZoom: 19,
				attribution: '&copy; <a href="http://www.openstreetmap.org/copyright">OpenStreetMap</a>'
			}).addTo(map);


			for (let i = 0; i < coordinates.length; i++) {


				marker = L.marker([coordinates[i].lat, coordinates[i].lng]).addTo(map);
				marker.bindPopup((i + 1) + " " + coordinates[i].datetime);
				if (i == coordinates.length - 1) {

					circle = L.circle([coordinates[i].lat, coordinates[i].lng], {
						color: 'red',
						fillColor: '#f03',
						fillOpacity: 0.5,
						radius: 20
					}).addTo(map);

				}


			}

		}
		else {

			document.getElementById("map").innerHTML = "<div class=\"text-center\"><strong>No hay datos este dia</strong></div>";


		}
	}
	catch (e) {


		dialogs.alert(e.message);
	}

}

async function playOnclick() {

	let record;
	let dialog;

	let guardRecordService;


	guardRecordService = new GuardRecordService();

	dialog = new Dialogs("Mirukuzuno", "error");
	if (document.getElementById("encryptationkey").value == null || document.getElementById("encryptationkey").value.trim() == "") {

		dialog.alert("Debe especificar una clave de encriptacion");


	}
	else if (document.getElementById("records").value == null || document.getElementById("records").value.trim() == "") {

		dialog.alert("Debe especificar una fecha");


	}
	else {

		try {


			record=await guardRecordService.getRecord(urlQuery.get("token"),document.getElementById("records").value)


			forensic = new ForensicEncryptationService(document.getElementById("encryptationkey").value.trim())
			dto = new Object();
			dto.preCryptHash = record.preencriptedhash;
			dto.ecryptData = record.encripteddata;
			dto.postCryptHash = record.postencriptedhash;
			record = forensic.deencryptData(dto);
			audio = new AudioClipService(record);
			audio.play();

		}
		catch (e) {

			dialog.alert(e.message);
		}



	}

}
async function reloadOnclick() {

	let node;
	let text;
	let dialog;
	let records;
	let guardRecordService;


	guardRecordService = new GuardRecordService();
	document.getElementById("records").innerHTML = "";
	dialog = new Dialogs("Mirukuzuno", "error");
	try {

		records = await guardRecordService.getRecords(urlQuery.get("token"));
		for (let i = 0; i < records.length; i++) {

			node = document.createElement("option");
			node.setAttribute("value", records[i].id);
			text = document.createTextNode(records[i].date);
			node.appendChild(text);
			document.getElementById("records").append(node);


		}

	}
	catch (e) {


		dialog.alert(e.message)

	}

}




