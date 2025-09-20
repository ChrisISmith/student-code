import styles from './AuthorCard.module.css';

export default function AuthorCard({author}) {
const imageSrc = `https://teapi.netlify.app${author.image}`;

  return (
    <article className={styles.authorCard}>
      <img
        className={styles.profile}
        src={imageSrc}
        alt={`Profile of ${author.fullName}`}
      />
      <section className={styles.details}>
        <h2 className={styles.name}>{author.fullName}</h2>
        <p className={styles.bio}>{author.about}</p>
      </section>
    </article>
  );
}
