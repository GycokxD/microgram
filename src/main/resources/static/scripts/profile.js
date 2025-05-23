
    const modal = document.getElementById('postModal');
    const modalImage = document.getElementById('modalImage');
    const modalCaption = document.getElementById('modalCaption');
    const modalPostId = document.getElementById('comment-post-id');
    const commentList = document.getElementById('commentList');
    const likeForm = document.getElementById("likeForm");
    const deleteForm = document.getElementById('deleteForm');
    const likeButton = document.getElementById('likeButton');

    modal.addEventListener('show.bs.modal', async event => {
    const trigger = event.relatedTarget;
    const imgSrc = trigger.getAttribute('data-img');
    const caption = trigger.getAttribute('data-caption');
    const postId = trigger.getAttribute('data-post-id');
    const likeCount = trigger.getAttribute("data-like-count");
    const isLiked = trigger.getAttribute("data-isLiked") === "true";
    if (isLiked) {
        likeButton.className = "btn btn-danger me-2";
    } else {
        likeButton.className = "btn btn-outline-danger me-2";
    }
    document.getElementById('likeCount').textContent = likeCount + " лайков";
    likeForm.action = `/posts/like/${postId}`;
    if (deleteForm) {
        deleteForm.action = `/posts/delete/${postId}`;
    }
    modalPostId.value = postId;
    modalImage.src = imgSrc;
    modalCaption.textContent += caption;

    try {
    const response = await fetch("/comments/" + postId);
    const comments = await response.json();

    commentList.innerHTML = '';

    comments.forEach(comment => {
    const p = document.createElement('p');
    p.className = 'mb-1';
    p.innerHTML = `<strong>${comment.username}:</strong> ${comment.content}`;
    commentList.appendChild(p);
});

} catch (err) {
    commentList.innerHTML = '<p class="text-danger">Ошибка загрузки комментариев</p>';
    console.error(err);
}
});
