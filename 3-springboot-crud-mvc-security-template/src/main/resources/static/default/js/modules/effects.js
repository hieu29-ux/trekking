/**
 * Module xử lý hiệu ứng
 */

const Effects = (function() {
  // Private variables
  const _butterflySelectors = '.butterfly, .butterfly-2, .butterfly-3';
  
  // Private methods
  function _initButterflyEffects() {
    const butterflies = document.querySelectorAll(_butterflySelectors);
    
    butterflies.forEach(function(butterfly, index) {
      setInterval(function() {
        butterfly.style.transform = 'translateY(-5px)';
        setTimeout(function() {
          butterfly.style.transform = 'translateY(0)';
        }, 500);
      }, 1000 + (index * 300));
    });
  }
  
  function _initHoverEffects() {
    // Thêm hiệu ứng hover cho các phần tử khác nếu cần
    const socialLinks = document.querySelectorAll('.social-link');
    
    socialLinks.forEach(link => {
      link.addEventListener('mouseenter', function() {
        this.style.transform = 'translateY(-5px)';
      });
      
      link.addEventListener('mouseleave', function() {
        this.style.transform = 'translateY(0)';
      });
    });
  }
  
  // Public methods
  function init() {
    _initButterflyEffects();
    _initHoverEffects();
    
    console.log('Effects module initialized');
  }
  
  // Expose public API
  return {
    init: init
  };
})();

export default Effects; 