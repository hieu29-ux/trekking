/**
 * Module xử lý đặt tour và modal
 */

const Booking = (function() {
  // Private variables
  const _tourBtnClass = '.tour-btn';
  const _modalId = 'modalDatTour';
  const _tourNameId = 'tourName';
  const _modalCloseClass = '.modal-close';
  const _modalBackgroundClass = '.modal-background';
  const _bookingFormId = 'datTourForm';
  
  // Private methods
  function _initTourBooking() {
    const tourButtons = document.querySelectorAll(_tourBtnClass);
    const modalDatTour = document.getElementById(_modalId);
    const modalClose = document.querySelector(_modalCloseClass);
    const modalBackground = document.querySelector(_modalBackgroundClass);
    const tourNameElement = document.getElementById(_tourNameId);
    
    if (!tourButtons.length || !modalDatTour || !modalClose || !modalBackground || !tourNameElement) {
      console.warn('Missing elements for tour booking');
      return;
    }
    
    // Xử lý nút chi tiết trong tour
    tourButtons.forEach(button => {
      button.addEventListener('click', function(e) {
        e.preventDefault();
        const tourItem = this.closest('.tour-info');
        const tourName = tourItem.querySelector('h3').textContent;
        const tourDate = tourItem.querySelector('.tour-date').textContent;
        
        // Cập nhật thông tin tour vào modal
        tourNameElement.textContent = tourName;
        
        // Đặt mặc định ngày khởi hành từ thông tin tour
        const dateParts = tourDate.match(/\d+/g);
        if (dateParts && dateParts.length >= 3) {
          const year = dateParts[2];
          const month = dateParts[1].padStart(2, '0');
          const day = dateParts[0].padStart(2, '0');
          document.getElementById('bookingDate').value = `${year}-${month}-${day}`;
        }
        
        // Hiển thị modal
        modalDatTour.classList.add('active');
      });
    });
    
    // Đóng modal
    _initCloseModal(modalDatTour, modalClose, modalBackground);
    
    // Xử lý form đặt tour
    _initBookingForm(modalDatTour, tourNameElement);
  }
  
  function _initCloseModal(modal, closeBtn, background) {
    if (closeBtn) {
      closeBtn.addEventListener('click', function() {
        modal.classList.remove('active');
      });
    }
    
    if (background) {
      background.addEventListener('click', function() {
        modal.classList.remove('active');
      });
    }
    
    // Thêm xử lý đóng modal khi ấn ESC
    document.addEventListener('keydown', function(e) {
      if (e.key === 'Escape' && modal.classList.contains('active')) {
        modal.classList.remove('active');
      }
    });
  }
  
  function _initBookingForm(modal, tourNameElement) {
    const bookingForm = document.getElementById(_bookingFormId);
    
    if (bookingForm) {
      bookingForm.addEventListener('submit', function(e) {
        e.preventDefault();
        
        const formData = new FormData(this);
        const bookingData = {
          name: formData.get('name'),
          email: formData.get('email'),
          phone: formData.get('phone'),
          date: formData.get('date'),
          people: formData.get('people'),
          note: formData.get('note'),
          tour: tourNameElement.textContent
        };
        
        // Mô phỏng gửi dữ liệu
        const submitBtn = this.querySelector('button[type="submit"]');
        submitBtn.disabled = true;
        submitBtn.textContent = 'Đang xử lý...';
        
        // Giả lập thời gian gửi
        setTimeout(function() {
          alert(`Cảm ơn bạn đã đặt tour ${bookingData.tour}!\nChúng tôi sẽ liên hệ lại với bạn qua email ${bookingData.email} hoặc số điện thoại ${bookingData.phone} trong thời gian sớm nhất.`);
          bookingForm.reset();
          submitBtn.disabled = false;
          submitBtn.textContent = 'Xác nhận đặt tour';
          modal.classList.remove('active');
        }, 1500);
      });
    }
  }
  
  // Public methods
  function init() {
    _initTourBooking();
    
    console.log('Booking module initialized');
  }
  
  // Expose public API
  return {
    init: init
  };
})();

export default Booking; 