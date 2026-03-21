/**
 * Module xử lý các form
 */

const Forms = (function() {
  // Private variables
  const _contactFormId = 'contactForm';
  const _newsletterFormClass = '.newsletter-form';
  
  // Private methods
  function _initContactForm() {
    const contactForm = document.getElementById(_contactFormId);
    
    if (contactForm) {
      contactForm.addEventListener('submit', function(e) {
        e.preventDefault();
        
        // Mô phỏng gửi form
        const submitBtn = this.querySelector('button[type="submit"]');
        submitBtn.disabled = true;
        submitBtn.textContent = 'Đang gửi...';
        
        // Giả lập thời gian gửi
        setTimeout(function() {
          alert('Cảm ơn bạn đã liên hệ! Chúng tôi sẽ phản hồi trong thời gian sớm nhất.');
          contactForm.reset();
          submitBtn.disabled = false;
          submitBtn.textContent = 'Gửi tin nhắn';
        }, 1500);
      });
    }
  }
  
  function _initNewsletterForm() {
    const newsletterForm = document.querySelector(_newsletterFormClass);
    
    if (newsletterForm) {
      newsletterForm.addEventListener('submit', function(e) {
        e.preventDefault();
        
        const emailInput = this.querySelector('input[type="email"]');
        const email = emailInput.value.trim();
        
        if (email) {
          alert(`Cảm ơn bạn đã đăng ký nhận tin với email: ${email}`);
          emailInput.value = '';
        }
      });
    }
  }
  
  // Public methods
  function init() {
    _initContactForm();
    _initNewsletterForm();
    
    console.log('Forms module initialized');
  }
  
  // Expose public API
  return {
    init: init
  };
})();

export default Forms; 