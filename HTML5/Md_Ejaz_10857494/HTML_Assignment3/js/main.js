(function () {
  var button = document.querySelector('.menu-toggle');
  var navigation = document.querySelector('#main-nav');

  document.documentElement.classList.add('js');

  function setMenuOpen(isOpen) {
    navigation.classList.toggle('is-open', isOpen);
    button.setAttribute('aria-expanded', String(isOpen));
    button.setAttribute('aria-label', isOpen ? 'Close navigation' : 'Open navigation');
  }

  button.addEventListener('click', function () {
    setMenuOpen(button.getAttribute('aria-expanded') !== 'true');
  });

  navigation.addEventListener('click', function (event) {
    if (event.target.closest('a')) {
      setMenuOpen(false);
    }
  });

  document.addEventListener('keydown', function (event) {
    if (event.key === 'Escape' && button.getAttribute('aria-expanded') === 'true') {
      setMenuOpen(false);
      button.focus();
    }
  });
}());
