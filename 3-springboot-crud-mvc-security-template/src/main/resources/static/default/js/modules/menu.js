/**
 * Module xử lý menu và điều hướng
 */

const Menu = (function() {
  // Private variables
  const _menuToggleId = 'mobileMenuToggle';
  const _mainNavId = 'mainNav';
  
  // Private methods
  function _initMobileMenu() {
    const menuToggle = document.getElementById(_menuToggleId);
    const mainNav = document.getElementById(_mainNavId);

    if (menuToggle && mainNav) {
      menuToggle.addEventListener('click', function() {
        mainNav.classList.toggle('active');
        menuToggle.classList.toggle('active');
      });
    }
  }
  
  function _handleSmoothScroll() {
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
      anchor.addEventListener('click', function (e) {
        e.preventDefault();
        
        const targetId = this.getAttribute('href');
        const targetElement = document.querySelector(targetId);
        
        if (targetElement) {
          window.scrollTo({
            top: targetElement.offsetTop - 70,
            behavior: 'smooth'
          });
          
          // Đóng menu mobile nếu đang mở
          const mainNav = document.getElementById(_mainNavId);
          const menuToggle = document.getElementById(_menuToggleId);
          
          if (mainNav && mainNav.classList.contains('active')) {
            mainNav.classList.remove('active');
            menuToggle.classList.remove('active');
          }
        }
      });
    });
  }
  
  function _handleScreenResize() {
    const mainNav = document.getElementById(_mainNavId);
    const menuToggle = document.getElementById(_menuToggleId);

    function checkScreenSize() {
      if (window.innerWidth > 768 && mainNav && menuToggle) {
        mainNav.classList.remove('active');
        menuToggle.classList.remove('active');
      }
    }
    
    // Lắng nghe sự kiện thay đổi kích thước màn hình
    window.addEventListener('resize', checkScreenSize);
    
    // Kiểm tra khi trang load
    checkScreenSize();
  }
  
  // Public methods
  function init() {
    _initMobileMenu();
    _handleSmoothScroll();
    _handleScreenResize();
    
    console.log('Menu module initialized');
  }
  
  // Expose public API
  return {
    init: init
  };
})();

export default Menu; 