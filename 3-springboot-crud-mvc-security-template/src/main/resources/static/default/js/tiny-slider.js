/**
 * Tiny Slider - Simplified version
 * https://github.com/ganlanyuan/tiny-slider
 */

var tns = (function() {
  
  function tns(options) {
    var slider = {
      container: document.querySelector(options.container),
      items: options.items || 1,
      slideBy: options.slideBy || 1,
      autoplay: options.autoplay || false,
      nav: options.nav || false,
      controls: options.controls !== undefined ? options.controls : true,
      responsive: options.responsive || {},
      initialized: false,
      index: 0,
      slides: [],
      timerId: null
    };
    
    // Khởi tạo slider
    function init() {
      if (!slider.container) return null;
      
      // Lấy các slides
      slider.slides = Array.from(slider.container.children);
      if (slider.slides.length === 0) return null;
      
      // Thiết lập container
      slider.container.style.position = 'relative';
      slider.container.style.overflow = 'hidden';
      slider.container.style.display = 'flex';
      slider.container.style.transition = 'transform 0.3s ease';
      
      // Thiết lập các slides
      slider.slides.forEach(function(slide) {
        slide.style.flex = '0 0 100%';
        slide.style.width = '100%';
      });
      
      // Tạo điều khiển nếu cần
      if (slider.controls) {
        createControls();
      }
      
      // Tạo nav dots nếu cần
      if (slider.nav) {
        createNav();
      }
      
      // Responsive
      handleResponsive();
      window.addEventListener('resize', handleResponsive);
      
      // Autoplay
      if (slider.autoplay) {
        startAutoplay();
      }
      
      slider.initialized = true;
      goTo(0);
      
      return slider;
    }
    
    // Xử lý responsive
    function handleResponsive() {
      var windowWidth = window.innerWidth;
      var itemsToShow = slider.items;
      
      for (var breakpoint in slider.responsive) {
        if (windowWidth >= breakpoint) {
          itemsToShow = slider.responsive[breakpoint].items || itemsToShow;
        }
      }
      
      slider.slides.forEach(function(slide) {
        slide.style.flex = '0 0 ' + (100 / itemsToShow) + '%';
        slide.style.width = (100 / itemsToShow) + '%';
      });
    }
    
    // Tạo các nút điều khiển
    function createControls() {
      var controlsContainer = document.createElement('div');
      controlsContainer.className = 'tns-controls';
      
      var prevButton = document.createElement('button');
      prevButton.textContent = (options.controlsText && options.controlsText[0]) || '<';
      prevButton.onclick = prev;
      
      var nextButton = document.createElement('button');
      nextButton.textContent = (options.controlsText && options.controlsText[1]) || '>';
      nextButton.onclick = next;
      
      controlsContainer.appendChild(prevButton);
      controlsContainer.appendChild(nextButton);
      
      slider.container.parentNode.insertBefore(controlsContainer, slider.container.nextSibling);
    }
    
    // Tạo nav dots
    function createNav() {
      var navContainer = document.createElement('div');
      navContainer.className = 'tns-nav';
      
      slider.slides.forEach(function(_, i) {
        var dot = document.createElement('button');
        dot.setAttribute('data-index', i);
        dot.addEventListener('click', function() {
          goTo(i);
        });
        navContainer.appendChild(dot);
      });
      
      slider.container.parentNode.insertBefore(navContainer, slider.container.nextSibling);
      updateNav();
    }
    
    // Cập nhật nav dots
    function updateNav() {
      if (!slider.nav) return;
      
      var dots = document.querySelector('.tns-nav').children;
      for (var i = 0; i < dots.length; i++) {
        if (i === slider.index) {
          dots[i].classList.add('active');
        } else {
          dots[i].classList.remove('active');
        }
      }
    }
    
    // Chuyển đến slide trước
    function prev() {
      goTo(slider.index - 1);
    }
    
    // Chuyển đến slide tiếp theo
    function next() {
      goTo(slider.index + 1);
    }
    
    // Chuyển đến slide theo index
    function goTo(index) {
      if (!slider.initialized) return;
      
      // Xử lý vòng lặp
      if (index < 0) {
        index = slider.slides.length - 1;
      } else if (index >= slider.slides.length) {
        index = 0;
      }
      
      slider.index = index;
      slider.container.style.transform = 'translateX(-' + (index * 100) + '%)';
      
      updateNav();
    }
    
    // Bắt đầu autoplay
    function startAutoplay() {
      slider.timerId = setInterval(function() {
        next();
      }, 3000);
    }
    
    // Dừng autoplay
    function stopAutoplay() {
      clearInterval(slider.timerId);
    }
    
    // Public API
    var publicApi = {
      goTo: goTo,
      next: next,
      prev: prev
    };
    
    // Khởi tạo slider và trả về API
    return init() ? publicApi : null;
  }
  
  return tns;
})(); 