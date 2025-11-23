function validatePhone(phone) {
	const phonePattern = /^[0-9]{10}$/; // Format: 0712345678
    return phonePattern.test(phone);
}


function validatePrice(price) {
    const priceCheck = /^\d+(\.\d{2})?$/; // Format: 1000.00 or 1000
    return priceCheck.test(price) && parseFloat(price) > 0;
}


function validateEmail(email) {
    const emailPattern = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,6}$/; // Basic email format 
    return emailPattern.test(email);
}



function validateForm() {
    const form = document.forms["vendorForm"];
    const phone = form["phone"].value;
    const price = form["price"].value;
    const email = form["email"].value;

    // Validate phone number
    if (!validatePhone(phone)) {
        alert("Please enter a valid phone number.");
        return false;
    }

    // Validate price
    if (!validatePrice(price)) {
        alert("Please enter a valid price (positive number, 1000.00 or 1000).");
        return false;
    }

    // Validate email
    if (!validateEmail(email)) {
        alert("Please enter a valid email address.");
        return false;
    }

    return true;
}
