/**
 * // Simple click effect for navigation
document.querySelectorAll('nav a').forEach(link => {
    link.addEventListener('click', function() {
        document.querySelector('.active').classList.remove('active');
        this.classList.add('active');
    });
});

function showAlert() {
    alert("Welcome to the Secure NovaBank Demo Dashboard. Redirecting...");
}

// Optional: Subtle mouse movement effect
document.addEventListener('mousemove', (e) => {
    const circles = document.querySelectorAll('.circle');
    let x = e.clientX / 50;
    let y = e.clientY / 50;
    
    circles[0].style.transform = `translate(${x}px, ${y}px)`;
    circles[1].style.transform = `translate(${-x}px, ${-y}px)`;
});
 * 
 */