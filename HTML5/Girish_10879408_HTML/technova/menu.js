const toggle = document.querySelector('.toggle');
const navigation = document.querySelector('#navigation');
const compact = window.matchMedia('(max-width: 56rem)');

function setExpanded(expanded) {
  toggle.setAttribute('aria-expanded', String(expanded));
  navigation.hidden = compact.matches && !expanded;
}

function synchronizeMenu() {
  toggle.hidden = !compact.matches;
  setExpanded(false);
}

toggle.addEventListener('click', () => setExpanded(navigation.hidden));
navigation.addEventListener('click', event => {
  if (event.target.closest('a')) setExpanded(false);
});
document.addEventListener('keydown', event => {
  if (event.key === 'Escape' && toggle.getAttribute('aria-expanded') === 'true') {
    setExpanded(false);
    toggle.focus();
  }
});
compact.addEventListener('change', synchronizeMenu);
synchronizeMenu();
