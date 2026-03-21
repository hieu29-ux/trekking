/**
 * Module xử lý slider
 */

const Slider = (function() {
  // Private variables
  const _sliderId = 'toursSlider';
  
  // Private methods
  function _initSlider() {
    // Kiểm tra xem thư viện tiny-slider có tồn tại không
    if (typeof tns === 'function') {
      const slider = tns({
        container: `#${_sliderId}`,
        items: 1,
        slideBy: 'page',
        autoplay: true,
        autoplayButtonOutput: false,
        controlsText: ['<', '>'],
        nav: true,
        responsive: {
          768: {
            items: 2
          },
          992: {
            items: 3
          }
        }
      });
      
      return slider;
    } else {
      console.warn('Tiny Slider library not found');
      
      // Fallback nếu không có thư viện tiny-slider
      _initFallbackSlider();
    }
    
    return null;
  }
  
  function _initFallbackSlider() {
    // Fallback đơn giản cho slider nếu không có thư viện
    const slider = document.getElementById(_sliderId);
    
    if (slider) {
      // Thêm class để style css
      slider.classList.add('fallback-slider');
      
      // Lấy tất cả các item
      const items = slider.querySelectorAll('.tour-item');
      
      // Xử lý hiển thị item dựa trên viewport
      const handleResize = () => {
        let itemsPerView = 1;
        
        if (window.innerWidth >= 992) {
          itemsPerView = 3;
        } else if (window.innerWidth >= 768) {
          itemsPerView = 2;
        }
        
        // Hiển thị số item tương ứng với viewport
        items.forEach((item, index) => {
          if (index < itemsPerView) {
            item.style.display = 'block';
          } else {
            item.style.display = 'none';
          }
        });
      };
      
      // Xử lý khi resize
      window.addEventListener('resize', handleResize);
      
      // Khởi tạo ban đầu
      handleResize();
    }
  }
  
  // Public methods
  function init() {
    const slider = _initSlider();
    
    console.log('Slider module initialized');
    
    return slider;
  }
  
  // Expose public API
  return {
    init: init
  };
})();

export default Slider; 