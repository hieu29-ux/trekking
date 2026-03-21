/**
 * Module xử lý nút Back to Top
 */

const BackToTop = (function() {
  // Private variables
  const _buttonId = 'back-to-top';
  const _visibleClass = 'visible';
  const _scrollDistance = 300; // Khoảng cách scroll để hiện nút
  
  // Private methods
  function _initBackToTop() {
    const backToTopButton = document.getElementById(_buttonId);
    
    if (!backToTopButton) {
      console.warn('Back to top button not found');
      return;
    }
    
    // Hiện/ẩn nút dựa trên vị trí scroll
    window.addEventListener('scroll', function() {
      if (window.pageYOffset > _scrollDistance) {
        backToTopButton.classList.add(_visibleClass);
      } else {
        backToTopButton.classList.remove(_visibleClass);
      }
    });
    
    // Xử lý sự kiện click
    backToTopButton.addEventListener('click', function() {
      // Cuộn mượt lên đầu trang
      window.scrollTo({
        top: 0,
        behavior: 'smooth'
      });
    });
  }
  
  // Public methods
  function init() {
    _initBackToTop();
    
    console.log('Back to Top module initialized');
  }
  
  // Expose public API
  return {
    init: init
  };
})();

export default BackToTop; 