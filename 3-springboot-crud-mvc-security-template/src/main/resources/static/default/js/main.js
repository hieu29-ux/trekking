/**
 * File JavaScript chính khởi tạo tất cả các module
 */

// Import các module
import BackToTop from './modules/backToTop.js';
import Booking from './modules/booking.js';
import Effects from './modules/effects.js';
import Forms from './modules/forms.js';
import Menu from './modules/menu.js';
import TourSearch from './modules/search.js';
import Slider from './modules/slider.js';

// Khởi tạo ứng dụng
const App = (function() {
  function init() {
    // Đảm bảo DOM đã load xong
    document.addEventListener('DOMContentLoaded', function() {
      console.log('App initializing...');
      
      // Khởi tạo tất cả module
      Menu.init();
      Effects.init();
      Forms.init();
      TourSearch.init();
      Booking.init();
      Slider.init();
      BackToTop.init();
      
      console.log('App initialization completed');
    });
  }
  
  return {
    init: init
  };
})();

// Khởi chạy ứng dụng
App.init(); 