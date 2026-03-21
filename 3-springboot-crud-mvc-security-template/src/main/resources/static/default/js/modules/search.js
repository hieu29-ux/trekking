/**
 * Module xử lý tìm kiếm tour
 */

const TourSearch = (function() {
  // Private variables
  const _searchFormId = 'searchTourForm';
  const _tourItemClass = '.tour-item';
  const _noResultId = 'noResultMessage';
  const _sliderId = 'toursSlider';
  
  // Private methods
  function _handleSearch() {
    const searchForm = document.getElementById(_searchFormId);
    
    if (searchForm) {
      searchForm.addEventListener('submit', function(e) {
        e.preventDefault();
        
        const location = document.getElementById('searchLocation').value;
        const date = document.getElementById('searchDate').value;
        const duration = document.getElementById('searchDuration').value;
        
        // Danh sách tour hiện tại
        const tourItems = document.querySelectorAll(_tourItemClass);
        let foundTours = 0;
        
        // Mô phỏng tìm kiếm
        tourItems.forEach(tour => {
          const tourName = tour.querySelector('h3').textContent.toLowerCase();
          const tourDate = tour.querySelector('.tour-date').textContent;
          
          // Lọc theo tiêu chí
          let matchLocation = true;
          let matchDate = true;
          let matchDuration = true;
          
          if (location && !tourName.includes(location.toLowerCase())) {
            matchLocation = false;
          }
          
          if (date && !tourDate.includes('tháng ' + date)) {
            matchDate = false;
          }
          
          // Thời lượng tour
          if (duration) {
            const durParts = duration.split('-');
            if (durParts.length === 2) {
              // Giả sử dựa vào tên tour để đoán thời lượng
              if (tourName.includes('sapa') && duration !== '3-5') {
                matchDuration = false;
              } else if (tourName.includes('hang sơn đoòng') && duration !== '6-10') {
                matchDuration = false;
              } else if (tourName.includes('núi bà đen') && duration !== '1-2') {
                matchDuration = false;
              }
            }
          }
          
          // Hiển thị hoặc ẩn tour phù hợp
          if (matchLocation && matchDate && matchDuration) {
            tour.style.display = 'block';
            foundTours++;
          } else {
            tour.style.display = 'none';
          }
        });
        
        // Xử lý thông báo không tìm thấy
        _handleNoResult(foundTours);
      });
      
      // Xử lý reset form
      searchForm.addEventListener('reset', function() {
        // Hiển thị lại tất cả các tour
        const tourItems = document.querySelectorAll(_tourItemClass);
        tourItems.forEach(tour => {
          tour.style.display = 'block';
        });
        
        // Xóa thông báo không tìm thấy
        const noResultMsg = document.getElementById(_noResultId);
        if (noResultMsg) {
          noResultMsg.remove();
        }
      });
    }
  }
  
  function _handleNoResult(foundTours) {
    const noResultMsg = document.getElementById(_noResultId);
    
    if (foundTours === 0) {
      if (!noResultMsg) {
        const message = document.createElement('div');
        message.id = _noResultId;
        message.className = 'no-result-message';
        message.textContent = 'Không tìm thấy tour phù hợp với tiêu chí của bạn.';
        
        const slider = document.getElementById(_sliderId);
        slider.parentNode.insertBefore(message, slider.nextSibling);
      }
    } else if (noResultMsg) {
      noResultMsg.remove();
    }
  }
  
  // Public methods
  function init() {
    _handleSearch();
    
    console.log('Tour Search module initialized');
  }
  
  // Expose public API
  return {
    init: init
  };
})();

export default TourSearch; 